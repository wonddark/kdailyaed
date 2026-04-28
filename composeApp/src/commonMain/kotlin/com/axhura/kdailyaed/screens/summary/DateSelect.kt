package com.axhura.kdailyaed.screens.summary

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight.Companion.W500
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateSelect(sheetState: SheetState) {
    val datePickerState =
        rememberDatePickerState(initialSelectedDateMillis = null)
    val vm = viewModel<SummaryViewModel>()

    ModalBottomSheet(
        onDismissRequest = { vm.onDatePickerDismissed() },
        sheetState = sheetState,
        containerColor = Color.hsl(159f, .56f, .09f),
        contentColor = Color.White.copy(alpha = 0.85f),
        modifier = Modifier.fillMaxWidth(),
        tonalElevation = 40.dp,
    ) {
        Column(
            modifier = Modifier.fillMaxSize().safeContentPadding(),
        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = false,
                colors =
                    DatePickerDefaults.colors(
                        containerColor = Color.hsl(159f, .56f, .09f),
                        weekdayContentColor = Color.White.copy(alpha = 0.85f),
                        dayContentColor = Color.White.copy(alpha = 0.85f),
                        todayDateBorderColor = Color.hsl(108f, .95f, .30f),
                        todayContentColor = Color.hsl(108f, .95f, .30f),
                        selectedDayContainerColor = Color.hsl(108f, .95f, .18f),
                        selectedDayContentColor = Color.White.copy(alpha = 0.9f),
                        selectedYearContainerColor = Color.hsl(108f, .95f, .18f),
                        selectedYearContentColor = Color.White.copy(alpha = 0.9f),
                    ),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = {
                        vm.onDatePickerDismissed()
                    },
                    shape = RoundedCornerShape(size = 8.dp),
                    modifier = Modifier.weight(1f, fill = true),
                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor = Color.hsl(108f, .7f, .12f),
                            contentColor = Color.hsl(0f, 0f, .8f),
                        ),
                ) {
                    Text(
                        text = "Cancel",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = W500,
                    )
                }

                Button(
                    onClick = {
                        if (datePickerState.selectedDateMillis !== null) {
                            vm.onDateSelected(datePickerState.selectedDateMillis!!)
                        }
                    },
                    shape = RoundedCornerShape(size = 8.dp),
                    modifier = Modifier.weight(1f, fill = true),
                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor = Color.hsl(108f, 1f, .18f),
                            contentColor = Color.White.copy(alpha = 0.9f),
                        ),
                ) {
                    Text(
                        text = "Confirm",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = W500,
                    )
                }
            }
        }
    }
}
