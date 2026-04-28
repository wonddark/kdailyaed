package com.axhura.kdailyaed.data

import kotlin.math.exp

class ExternalRepository {
    private val externalDataSource = ExternalDataSource()

    val sessionStatus = externalDataSource.sessionStatus

    suspend fun loginWithEmail(
        email: String,
        pass: String,
    ) = externalDataSource.loginWithEmail(id = email, pass = pass)

    suspend fun logout() = externalDataSource.logout()

    suspend fun register(
        email: String,
        pass: String,
    ) = externalDataSource.register(id = email, pass = pass)

    suspend fun getDailySummary(date: String) = externalDataSource.getDailySummary(date = date)

    suspend fun getMonthlySummary(date: String) = externalDataSource.getMonthlySummary(date = date)

    suspend fun getMonthlyHistory(date: String) = externalDataSource.getMonthlyHistory(date = date)

    suspend fun updateData(
        date: String,
        income: Float,
        expenses: Float,
        notes: String,
    ) = externalDataSource.updateData(
        date = date,
        income = income,
        expenses = expenses,
        notes = notes,
    )
}

val externalRepository = ExternalRepository()
