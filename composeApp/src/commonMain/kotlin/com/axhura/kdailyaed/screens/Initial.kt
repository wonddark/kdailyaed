package com.axhura.kdailyaed.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Initial() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.aligned(alignment = Alignment.CenterVertically),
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
        CircularProgressIndicator(color = Color.hsl(108f, 1f, .18f))
    }
}
