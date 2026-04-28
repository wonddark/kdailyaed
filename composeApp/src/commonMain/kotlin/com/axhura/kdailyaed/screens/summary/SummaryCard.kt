package com.axhura.kdailyaed.screens.summary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.LastBaseline
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.W300
import androidx.compose.ui.unit.dp
import dailyaed.composeapp.generated.resources.Res
import dailyaed.composeapp.generated.resources.geist_bold
import dailyaed.composeapp.generated.resources.geist_light
import dailyaed.composeapp.generated.resources.geist_medium
import dailyaed.composeapp.generated.resources.geist_regular
import dailyaed.composeapp.generated.resources.geist_semibold
import dailyaed.composeapp.generated.resources.poppins_light
import dailyaed.composeapp.generated.resources.poppins_medium
import dailyaed.composeapp.generated.resources.poppins_regular
import dailyaed.composeapp.generated.resources.poppins_semibold
import org.jetbrains.compose.resources.Font

@Composable
fun SummaryCard(
    title: String,
    value: String,
) {
    val geist =
        FontFamily(
            Font(Res.font.geist_light, FontWeight.Light),
            Font(Res.font.geist_regular, FontWeight.Normal),
            Font(Res.font.geist_medium, FontWeight.Medium),
            Font(Res.font.geist_semibold, FontWeight.SemiBold),
            Font(Res.font.geist_bold, FontWeight.Bold),
        )

    val poppins =
        FontFamily(
            Font(Res.font.poppins_light, FontWeight.Light),
            Font(Res.font.poppins_regular, FontWeight.Normal),
            Font(Res.font.poppins_medium, FontWeight.Medium),
            Font(Res.font.poppins_semibold, FontWeight.SemiBold),
        )
    Card(
        modifier =
            Modifier
                .fillMaxWidth(),
        colors =
            CardDefaults.cardColors(
                containerColor =
                    Color
                        .hsl(160f, .47f, .11f),
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(1.dp),
            modifier =
                Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 20.dp,
                ),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = Color.hsl(157f, .22f, .72f),
            )

            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = W300,
                    fontFamily = poppins,
                    color = Color.hsl(147f, 1f, .98f),
                    modifier = Modifier.alignBy(alignmentLine = LastBaseline),
                )
                Text(
                    text = "AED",
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = geist,
                    modifier = Modifier.alignBy(alignmentLine = LastBaseline),
                    color = Color.hsl(161f, .18f, .36f),
                )
            }
        }
    }
}
