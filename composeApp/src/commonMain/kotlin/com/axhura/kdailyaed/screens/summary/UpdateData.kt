package com.axhura.kdailyaed.screens.summary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.W500
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.axhura.kdailyaed.components.Input
import dailyaed.composeapp.generated.resources.Res
import dailyaed.composeapp.generated.resources.geist_bold
import dailyaed.composeapp.generated.resources.geist_light
import dailyaed.composeapp.generated.resources.geist_medium
import dailyaed.composeapp.generated.resources.geist_regular
import dailyaed.composeapp.generated.resources.geist_semibold
import org.jetbrains.compose.resources.Font

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateData(sheetState: SheetState) {
    val vm = viewModel<SummaryViewModel>()
    val income = mutableStateOf("")
    val expenses = mutableStateOf("")
    val notes = mutableStateOf("")
    val geist =
        FontFamily(
            Font(Res.font.geist_light, FontWeight.Light),
            Font(Res.font.geist_regular, FontWeight.Normal),
            Font(Res.font.geist_medium, FontWeight.Medium),
            Font(Res.font.geist_semibold, FontWeight.SemiBold),
            Font(Res.font.geist_bold, FontWeight.Bold),
        )

    ModalBottomSheet(
        onDismissRequest = { vm.toggleUpdateDataVisibility() },
        sheetState = sheetState,
        containerColor = Color.hsl(159f, .56f, .09f),
        contentColor = Color.White.copy(alpha = 0.85f),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.fillMaxSize().safeContentPadding(),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Text(
                text = "Update data",
                style = MaterialTheme.typography.titleMedium,
                fontFamily = geist,
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier =
                    Modifier
                        .fillMaxWidth(),
            ) {
                Input(
                    value = income.value,
                    onChange = {
                        if (it.isNotBlank()) {
                            income.value = it
                        }
                    },
                    placeholder = "Insert the income",
                    keyboardOptions =
                        KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next,
                        ),
                    singleLine = true,
                )

                Input(
                    value = expenses.value,
                    onChange = {
                        expenses.value = it
                    },
                    placeholder = "Insert the expenses",
                    keyboardOptions =
                        KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next,
                        ),
                    singleLine = true,
                )

                Input(
                    value = notes.value,
                    onChange = {
                        notes.value = it
                    },
                    placeholder = "Optional notes",
                    keyboardOptions =
                        KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next,
                        ),
                    singleLine = false,
                    minLines = 4,
                    maxLines = 4,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = {
                        vm.toggleUpdateDataVisibility()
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
                        vm.updateData(
                            income = income.value.toFloatOrNull() ?: 0f,
                            expenses = expenses.value.toFloatOrNull() ?: 0f,
                            notes = notes.value,
                        )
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
