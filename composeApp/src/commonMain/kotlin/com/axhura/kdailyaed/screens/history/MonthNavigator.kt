package com.axhura.kdailyaed.screens.history

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dailyaed.composeapp.generated.resources.Res
import dailyaed.composeapp.generated.resources.arrow_left_24px
import dailyaed.composeapp.generated.resources.arrow_right_24px
import org.jetbrains.compose.resources.painterResource

@Composable
fun MonthNavigator() {
    val vm = viewModel<HistoryViewModel>()
    val uiState by vm.uiState.collectAsStateWithLifecycle()

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
    ) {
        OutlinedIconButton(
            onClick = { vm.previousMonth() },
            colors =
                IconButtonDefaults.outlinedIconButtonColors(
                    contentColor =
                        Color.hsl(360f, 0f, .8f),
                ),
            border =
                BorderStroke(
                    width = 0.dp,
                    color = Color.hsl(360f, 0f, .8f, .35f),
                ),
        ) {
            Icon(painter = painterResource(Res.drawable.arrow_left_24px), contentDescription = "previous_month")
        }

        Text(
            text = uiState.date,
            style = MaterialTheme.typography.titleMedium,
            modifier =
                Modifier
                    .weight(weight = 1f, fill = true)
                    .align(alignment = Alignment.CenterVertically),
            color = Color.hsl(360f, 0f, .8f),
            textAlign = TextAlign.Center,
        )

        OutlinedIconButton(
            onClick = { vm.nextMonth() },
            colors =
                IconButtonDefaults.outlinedIconButtonColors(
                    contentColor =
                        Color.hsl(360f, 0f, .8f),
                ),
            border =
                BorderStroke(
                    width = 0.dp,
                    color = Color.hsl(360f, 0f, .8f, .35f),
                ),
        ) {
            Icon(painter = painterResource(Res.drawable.arrow_right_24px), contentDescription = "next_month")
        }
    }
}
