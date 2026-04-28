package com.axhura.kdailyaed.screens.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.axhura.kdailyaed.components.ScreenHeader

@Composable
fun HistoryScreen(navigator: NavHostController) {
    val vm = viewModel<HistoryViewModel>()
    val uiState by vm.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    Column(
        modifier =
            Modifier
                .background(
                    brush =
                        Brush.verticalGradient(
                            colors =
                                listOf(
                                    Color.hsl(159f, .56f, .09f),
                                    Color.hsl(159f, .56f, .08f),
                                    Color.hsl(159f, .56f, .07f),
                                    Color.hsl(159f, .56f, .07f),
                                    Color.hsl(159f, .56f, .07f),
                                    Color.hsl(159f, .56f, .07f),
                                ),
                        ),
                ).fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        ScreenHeader(
            heading = "Monthly History",
            navigator = navigator,
            enableBack = true,
        )

        MonthNavigator()

        Spacer(modifier = Modifier.height(height = 12.dp))

        if (uiState.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(size = 48.dp),
                color = Color.hsl(159f, .56f, .15f),
            )
        } else {
            if (uiState.data.isNotEmpty()) {
                LazyColumn(
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(items = uiState.data, key = { it.id }) {
                        HistoryCard(summary = it)
                    }
                }
            } else {
                Text(text = "No records found in this month")
            }
        }
    }
}
