package com.axhura.kdailyaed.screens.summary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.axhura.kdailyaed.data.Summary
import com.axhura.kdailyaed.data.externalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.YearMonth
import kotlinx.datetime.format
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlinx.datetime.until
import kotlin.math.exp
import kotlin.time.Clock
import kotlin.time.Instant

enum class ActiveView {
    DAILY,
    MONTHLY,
}

data class UiState(
    val todayData: Summary,
    val isLoading: Boolean = false,
    val todayLabel: String = "",
    val queryDate: String = "",
    val isDatePickerVisible: Boolean = false,
    val activeView: ActiveView = ActiveView.DAILY,
    val isUpdateDateVisible: Boolean = false,
    val isUpdatingData: Boolean = false,
)

class SummaryViewModel : ViewModel() {
    private val today: String =
        Clock.System
            .todayIn(TimeZone.currentSystemDefault())
            .format(
                format =
                    LocalDate.Format {
                        year()
                        char('-')
                        monthNumber()
                        char('-')
                        day()
                    },
            )

    private val date: LocalDate =
        LocalDate.parse(
            input = today,
            format =
                LocalDate.Format {
                    year()
                    char('-')
                    monthNumber()
                    char('-')
                    day()
                },
        )

    private fun getTodayLabel(date: LocalDate): String {
        if (date.until(
                other = Clock.System.todayIn(TimeZone.currentSystemDefault()),
                unit = DateTimeUnit.DAY,
            ) == 0L
        ) {
            return "Today, ${
                date.format(
                    format =
                        LocalDate.Format {
                            monthName(
                                names =
                                    MonthNames(
                                        names =
                                            listOf(
                                                "Jan",
                                                "Feb",
                                                "Mar",
                                                "Apr",
                                                "May",
                                                "Jun",
                                                "Jul",
                                                "Aug",
                                                "Sep",
                                                "Oct",
                                                "Nov",
                                                "Dec",
                                            ),
                                    ),
                            )
                            char(' ')
                            day()
                            char(',')
                            char(' ')
                            year()
                        },
                )
            }"
        } else {
            return date.format(
                format =
                    LocalDate.Format {
                        monthName(
                            names =
                                MonthNames(
                                    names =
                                        listOf(
                                            "Jan",
                                            "Feb",
                                            "Mar",
                                            "Apr",
                                            "May",
                                            "Jun",
                                            "Jul",
                                            "Aug",
                                            "Sep",
                                            "Oct",
                                            "Nov",
                                            "Dec",
                                        ),
                                ),
                        )
                        char(' ')
                        day()
                        char(',')
                        char(' ')
                        year()
                    },
            )
        }
    }

    private val _uiState =
        MutableStateFlow(
            value =
                UiState(
                    todayData = Summary(date = today),
                    queryDate = today,
                    todayLabel = getTodayLabel(date = date),
                ),
        )
    val uiState: StateFlow<UiState> =
        _uiState.onStart { loadData() }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue =
                UiState(
                    todayData = Summary(date = today),
                    queryDate = today,
                    todayLabel = getTodayLabel(date = date),
                ),
        )

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(isLoading = true)
            }

            if (uiState.value.activeView === ActiveView.DAILY) {
                _uiState.update {
                    it.copy(
                        todayData =
                            externalRepository.getDailySummary(date = uiState.value.queryDate),
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        todayData =
                            externalRepository
                                .getMonthlySummary(
                                    date = uiState.value.queryDate,
                                ),
                    )
                }
            }

            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = false,
                )
            }
        }
    }

    fun onDateSelected(dateMillis: Long) {
        val instant = Instant.fromEpochMilliseconds(dateMillis)
        val localDate =
            instant.toLocalDateTime(TimeZone.currentSystemDefault()).date
        val localDateString =
            localDate
                .format(
                    format =
                        LocalDate.Format {
                            year()
                            char('-')
                            monthNumber()
                            char('-')
                            day()
                        },
                )
        _uiState.update { currentState ->
            currentState.copy(
                queryDate = localDateString,
                isDatePickerVisible = false,
                todayLabel = getTodayLabel(date = localDate),
            )
        }
        loadData()
    }

    // Function to handle the dismiss event
    fun onDatePickerDismissed() {
        _uiState.update { currentState ->
            currentState.copy(isDatePickerVisible = false)
        }
    }

    // Function to show the picker
    fun showDatePicker() {
        _uiState.update { currentState ->
            currentState.copy(isDatePickerVisible = true)
        }
    }

    fun changeActiveView(newView: ActiveView) {
        _uiState.update { currentState ->
            currentState.copy(activeView = newView)
        }
        loadData()
    }

    fun toggleUpdateDataVisibility() {
        _uiState.update { it.copy(isUpdateDateVisible = !it.isUpdateDateVisible) }
    }

    fun updateData(
        income: Float,
        expenses: Float,
        notes: String,
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isUpdatingData = true)
            }

            externalRepository.updateData(
                date = uiState.value.queryDate,
                income = income,
                expenses = expenses,
                notes = notes,
            )
            val resp =
                if (uiState.value.activeView === ActiveView.DAILY) {
                    externalRepository.getDailySummary(date = uiState.value.queryDate)
                } else {
                    externalRepository
                        .getMonthlySummary(
                            date = uiState.value.queryDate,
                        )
                }

            _uiState.update {
                it.copy(isUpdatingData = false, todayData = resp)
            }
        }
    }
}
