package com.axhura.kdailyaed.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.axhura.kdailyaed.data.Summary
import com.axhura.kdailyaed.data.externalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.number

data class HistoryState(
    val date: String = "2026-01-15",
    val data: List<Summary> = emptyList(),
    val isLoading: Boolean = false,
)

class HistoryViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(value = HistoryState())
    val uiState =
        _uiState
            .onStart { loadData() }
            .stateIn(
                scope = viewModelScope,
                started =
                    SharingStarted
                        .WhileSubscribed(stopTimeoutMillis = 10_000L),
                initialValue = HistoryState(),
            )

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            println(_uiState.value.date)
            val data = externalRepository.getMonthlyHistory(date = _uiState.value.date)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    data = data,
                )
            }
        }
    }

    fun previousMonth() {
        viewModelScope.launch {
            val currentDate =
                LocalDate.parse(
                    input = _uiState.value.date,
                    format =
                        LocalDate.Format {
                            year()
                            char('-')
                            monthNumber()
                            char('-')
                            day()
                        },
                )

            val currentMonth = currentDate.month.number

            val previousMonth =
                LocalDate(
                    month = if (currentMonth > 1) currentMonth - 1 else 12,
                    year = if (currentMonth > 1) currentDate.year else currentDate.year - 1,
                    day = 1,
                ).format(
                    LocalDate.Format {
                        year()
                        char('-')
                        monthNumber()
                        char('-')
                        day()
                    },
                )

            _uiState.update {
                it.copy(date = previousMonth)
            }

            loadData()
        }
    }

    fun nextMonth() {
        viewModelScope.launch {
            val currentDate =
                LocalDate.parse(
                    input = _uiState.value.date,
                    format =
                        LocalDate.Format {
                            year()
                            char('-')
                            monthNumber()
                            char('-')
                            day()
                        },
                )

            val currentMonth = currentDate.month.number

            val nextMonth =
                LocalDate(
                    month = if (currentMonth < 12) currentMonth + 1 else 1,
                    year = if (currentMonth < 12) currentDate.year else currentDate.year + 1,
                    day = 1,
                ).format(
                    LocalDate.Format {
                        year()
                        char('-')
                        monthNumber()
                        char('-')
                        day()
                    },
                )

            _uiState.update {
                it.copy(date = nextMonth)
            }

            loadData()
        }
    }
}
