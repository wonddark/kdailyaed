package com.axhura.kdailyaed.data

import com.axhura.kdailyaed.BuildConfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.FlowType
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.auth.user.UserInfo
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate
import kotlinx.datetime.YearMonth
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.serialization.Serializable
import kotlin.math.exp

@Serializable
data class Summary(
    val id: String = "",
    val income: Float = 0f,
    val expenses: Float = 0f,
    val profit: Float = 0f,
    val date: String = "",
    val notes: String = "",
)

@Serializable
data class SummaryPayload(
    val income: Float = 0f,
    val expenses: Float = 0f,
    val date: String?,
    val notes: String?,
)

class ExternalDataSource {
    private val supabaseClient: SupabaseClient =
        createSupabaseClient(
            supabaseUrl = BuildConfig.PROJECT_URL,
            supabaseKey = BuildConfig.PROJECT_KEY,
        ) {
            install(Postgrest)
            install(Auth) {
                flowType = FlowType.PKCE
                scheme = "app"
                host = "supabase.com"
            }
        }

    private fun getMonthStart(date: String): String {
        val year =
            LocalDate
                .Format {
                    year()
                    char('-')
                    monthNumber()
                    char('-')
                    day()
                }.parse(date)
                .year
        val month =
            LocalDate
                .Format {
                    year()
                    char('-')
                    monthNumber()
                    char('-')
                    day()
                }.parse(date)
                .month
        return LocalDate(year = year, month = month, day = 1).format(
            format =
                LocalDate.Format {
                    year()
                    char('-')
                    monthNumber()
                    char('-')
                    day()
                },
        )
    }

    private fun getMonthEnd(date: String): String {
        val year =
            LocalDate
                .Format {
                    year()
                    char('-')
                    monthNumber()
                    char('-')
                    day()
                }.parse(date)
                .year
        val month =
            LocalDate
                .Format {
                    year()
                    char('-')
                    monthNumber()
                    char('-')
                    day()
                }.parse(date)
                .month
        return LocalDate(
            year = year,
            month = month,
            day =
                YearMonth(
                    year = year,
                    month = month,
                ).lastDay.day,
        ).format(
            format =
                LocalDate.Format {
                    year()
                    char('-')
                    monthNumber()
                    char('-')
                    day()
                },
        )
    }

    val sessionStatus: Flow<SessionStatus> = supabaseClient.auth.sessionStatus

    suspend fun loginWithEmail(
        id: String,
        pass: String,
    ) {
        supabaseClient.auth.signInWith(Email) {
            email = id
            password = pass
        }
    }

    suspend fun logout() {
        supabaseClient.auth.signOut()
    }

    suspend fun register(
        id: String,
        pass: String,
    ): UserInfo? =
        supabaseClient.auth.signUpWith(Email) {
            email = id
            password = pass
        }

    suspend fun getDailySummary(date: String): Summary {
        val resp =
            supabaseClient
                .from(table = "records")
                .select(columns = Columns.raw("income, expenses, profit, date, notes")) {
                    filter {
                        Summary::date eq date
                    }
                }.decodeList<Summary>()

        if (resp.isNotEmpty()) {
            return resp[0]
        }

        return Summary(date = date)
    }

    suspend fun getMonthlyHistory(date: String) =
        supabaseClient
            .from(table = "records")
            .select(columns = Columns.ALL) {
                filter {
                    and {
                        Summary::date gte getMonthStart(date)
                        Summary::date lte getMonthEnd(date)
                    }
                }
                order(column = Summary::date.name, order = Order.DESCENDING)
            }.decodeList<Summary>()

    suspend fun getMonthlySummary(date: String): Summary {
        val resp = getMonthlyHistory(date)
        return resp
            .fold(Summary(), { acc, current ->
                Summary(
                    income = acc.income + current.income,
                    expenses = acc.expenses + current.expenses,
                    profit = acc.profit + current.profit,
                )
            })
            .copy(date = getMonthStart(date))
    }

    suspend fun updateData(
        date: String,
        income: Float,
        expenses: Float,
        notes: String,
    ) {
        val resp =
            supabaseClient
                .from("records")
                .select {
                    filter {
                        Summary::date eq date
                    }
                }.decodeSingleOrNull<Summary>()

        if (resp === null) {
            supabaseClient
                .from("records")
                .insert(
                    SummaryPayload(
                        date = date,
                        income = income,
                        expenses = expenses,
                        notes = notes,
                    ),
                )
        } else {
            supabaseClient
                .from("records")
                .update(
                    SummaryPayload(
                        date = date,
                        income = income,
                        expenses = expenses,
                        notes = notes,
                    ),
                ) {
                    filter {
                        SummaryPayload::date eq date
                    }
                }
        }
    }
}
