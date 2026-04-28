package com.axhura.kdailyaed.screens.summary

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.axhura.kdailyaed.components.ScreenHeader
import dailyaed.composeapp.generated.resources.Res
import dailyaed.composeapp.generated.resources.edit_square_24px
import dailyaed.composeapp.generated.resources.history_24px
import dailyaed.composeapp.generated.resources.share_24px
import org.jetbrains.compose.resources.painterResource

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class,
)
@Composable
fun SummaryScreen(navigator: NavHostController) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(0.dp),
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
        val vm = viewModel<SummaryViewModel>()
        val uiState by vm.uiState.collectAsStateWithLifecycle()
        val selectDateState = rememberModalBottomSheetState()
        val upDateDataState = rememberModalBottomSheetState()

        ScreenHeader(
            navigator = navigator,
            heading = "Summary",
            enableControls = true,
            bottom =
                {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            uiState.todayLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.hsl(161f, .18f, .36f),
                        )

                        Spacer(modifier = Modifier.width(width = 6.dp))

                        Text(
                            text =
                                buildAnnotatedString {
                                    withLink(
                                        LinkAnnotation.Clickable(
                                            tag = "change-date",
                                            styles =
                                                TextLinkStyles(
                                                    style =
                                                        SpanStyle(
                                                            color =
                                                                Color.hsl(
                                                                    42f,
                                                                    .48f,
                                                                    .57f,
                                                                ),
                                                            fontSize = MaterialTheme.typography.bodySmall.fontSize,
                                                            fontWeight = W600,
                                                        ),
                                                ),
                                            linkInteractionListener = {
                                                vm.showDatePicker()
                                            },
                                        ),
                                    ) {
                                        append("Change Date")
                                    }
                                },
                        )
                    }
                },
        )

        Row {
            Button(
                onClick = {
                    vm.changeActiveView(newView = ActiveView.DAILY)
                },
                modifier = Modifier.weight(weight = 1f, fill = true),
                shape =
                    RoundedCornerShape(
                        topStart = 24.dp,
                        bottomStart = 24.dp,
                    ),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            if (uiState.activeView ===
                                ActiveView.DAILY
                            ) {
                                Color.hsl(160f, .39f, .17f)
                            } else {
                                Color.hsl(160f, .39f, .12f)
                            },
                        contentColor = Color.hsl(360f, 1f, 1f, .85f),
                    ),
                border =
                    BorderStroke(
                        width = 1.dp,
                        color =
                            Color
                                .hsl(
                                    hue = 160f,
                                    saturation = .39f,
                                    lightness = .19f,
                                ),
                    ),
            ) {
                Text(
                    text = "Daily",
                )
            }

            Button(
                onClick = {
                    vm.changeActiveView(newView = ActiveView.MONTHLY)
                },
                modifier = Modifier.weight(weight = 1f, fill = true),
                shape =
                    RoundedCornerShape(
                        topEnd = 24.dp,
                        bottomEnd = 24.dp,
                    ),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            if (uiState.activeView ===
                                ActiveView.MONTHLY
                            ) {
                                Color.hsl(160f, .39f, .17f)
                            } else {
                                Color.hsl(160f, .39f, .12f)
                            },
                        contentColor = Color.hsl(360f, 1f, 1f, .85f),
                    ),
                border =
                    BorderStroke(
                        width = 1.dp,
                        color =
                            Color
                                .hsl(
                                    hue = 160f,
                                    saturation = .39f,
                                    lightness = .19f,
                                ),
                    ),
            ) {
                Text(
                    text = "Monthly",
                )
            }
        }

        Spacer(modifier = Modifier.height(height = 16.dp))

        if (uiState.isLoading) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.aligned(alignment = Alignment.CenterVertically),
                modifier = Modifier.fillMaxSize(),
            ) {
                CircularProgressIndicator(color = Color.hsl(108f, 1f, .18f))
            }
        } else {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SummaryCard(
                        "Today's Income",
                        uiState.todayData.income.toString(),
                    )
                    SummaryCard(
                        "Today's Expenses",
                        uiState.todayData.expenses.toString(),
                    )
                    SummaryCard(
                        "Today's Profit",
                        uiState.todayData.profit.toString(),
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceAround,
                        modifier =
                            Modifier
                                .fillMaxWidth(),
                    ) {
                        Column(
                            verticalArrangement =
                                Arrangement
                                    .spacedBy(
                                        space = 6.dp,
                                        alignment = Alignment.CenterVertically,
                                    ),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier =
                                Modifier
                                    .clickable(onClick = {}, role = Role.Button)
                                    .width(width = 64.dp)
                                    .height(height = 64.dp),
                        ) {
                            Icon(
                                painter = painterResource(Res.drawable.share_24px),
                                contentDescription = "Share by WhatsApp",
                                tint = Color.hsl(0f, 0f, .8f),
                            )

                            Text(
                                text = "Share",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.hsl(0f, 0f, .8f),
                                textAlign = TextAlign.Center,
                            )
                        }

                        Column(
                            verticalArrangement =
                                Arrangement
                                    .spacedBy(
                                        space = 6.dp,
                                        alignment = Alignment.CenterVertically,
                                    ),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier =
                                Modifier
                                    .clickable(onClick = {
                                        vm.toggleUpdateDataVisibility()
                                    }, role = Role.Button)
                                    .width(width = 64.dp)
                                    .height(height = 64.dp),
                        ) {
                            Icon(
                                painter = painterResource(Res.drawable.edit_square_24px),
                                contentDescription = "Update Values",
                                tint = Color.hsl(0f, 0f, .8f),
                            )

                            Text(
                                text = "Update",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.hsl(0f, 0f, .8f),
                                textAlign = TextAlign.Center,
                            )
                        }

                        Column(
                            verticalArrangement =
                                Arrangement
                                    .spacedBy(
                                        space = 6.dp,
                                        alignment = Alignment.CenterVertically,
                                    ),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier =
                                Modifier
                                    .clickable(onClick = {
                                        navigator.navigate("history")
                                    }, role = Role.Button)
                                    .width(width = 64.dp)
                                    .height(height = 64.dp),
                        ) {
                            Icon(
                                painter = painterResource(Res.drawable.history_24px),
                                contentDescription = "Monthly History",
                                tint = Color.hsl(0f, 0f, .8f),
                            )

                            Text(
                                text = "History",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.hsl(0f, 0f, .8f),
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            }
        }

        if (uiState.isDatePickerVisible) {
            DateSelect(
                sheetState = selectDateState,
            )
        }

        if (uiState.isUpdateDateVisible) {
            UpdateData(
                sheetState = upDateDataState,
            )
        }
    }
}
