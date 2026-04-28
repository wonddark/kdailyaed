package com.axhura.kdailyaed.screens.history

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.axhura.kdailyaed.data.Summary
import dailyaed.composeapp.generated.resources.Res
import dailyaed.composeapp.generated.resources.geist_bold
import dailyaed.composeapp.generated.resources.geist_light
import dailyaed.composeapp.generated.resources.geist_medium
import dailyaed.composeapp.generated.resources.geist_regular
import dailyaed.composeapp.generated.resources.geist_semibold
import dailyaed.composeapp.generated.resources.north_24px
import dailyaed.composeapp.generated.resources.poppins_light
import dailyaed.composeapp.generated.resources.poppins_medium
import dailyaed.composeapp.generated.resources.poppins_regular
import dailyaed.composeapp.generated.resources.poppins_semibold
import dailyaed.composeapp.generated.resources.south_24px
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource

@Composable
fun HistoryCard(summary: Summary) {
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
                contentColor = Color.hsl(147f, 0f, .75f),
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border =
            BorderStroke(
                width = 1.dp,
                color =
                    Color
                        .hsl(160f, .47f, .15f),
            ),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier =
                Modifier.padding(vertical = 8.dp, horizontal = 12.dp),
        ) {
            Row {
                Text(
                    text = summary.date,
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = geist,
                    color = Color.hsl(147f, 0f, .6f),
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(space = 1.dp),
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Icon(
                            painter = painterResource(Res.drawable.north_24px),
                            contentDescription = "up",
                            modifier = Modifier.size(size = 12.dp),
                            tint = Color.hsl(120f, 1f, .55f),
                        )
                    }
                    Column(
                        modifier = Modifier.width(width = 85.dp),
                    ) {
                        Text(
                            text = "Income",
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = geist,
                        )
                    }
                    Column(
                        modifier = Modifier.width(width = 35.dp),
                        horizontalAlignment = Alignment.End,
                    ) {
                        Text(
                            text = "AED",
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = geist,
                            color = Color.hsl(0f, 0f, 1f, .75f),
                        )
                    }
                    Column(
                        modifier = Modifier.weight(weight = 1f, fill = true),
                    ) {
                        Text(
                            text = summary.income.toString(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = poppins,
                        )
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Icon(
                            painter = painterResource(Res.drawable.south_24px),
                            contentDescription = "down",
                            modifier = Modifier.size(size = 12.dp),
                            tint = Color.hsl(0f, 1f, .55f),
                        )
                    }
                    Column(
                        modifier = Modifier.width(width = 85.dp),
                    ) {
                        Text(
                            text = "Expenses",
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = geist,
                        )
                    }
                    Column(
                        modifier = Modifier.width(width = 35.dp),
                        horizontalAlignment = Alignment.End,
                    ) {
                        Text(
                            text = "AED",
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = geist,
                        )
                    }
                    Column(
                        modifier = Modifier.weight(weight = 1f, fill = true),
                    ) {
                        Text(
                            text = summary.expenses.toString(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = poppins,
                        )
                    }
                }
            }
        }
    }
}
