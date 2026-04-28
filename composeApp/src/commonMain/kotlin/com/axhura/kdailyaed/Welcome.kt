package com.axhura.kdailyaed

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.text.font.FontWeight.Companion.W700
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import dailyaed.composeapp.generated.resources.Res
import dailyaed.composeapp.generated.resources.geist_bold
import dailyaed.composeapp.generated.resources.geist_light
import dailyaed.composeapp.generated.resources.geist_medium
import dailyaed.composeapp.generated.resources.geist_regular
import dailyaed.composeapp.generated.resources.geist_semibold
import org.jetbrains.compose.resources.Font

@Composable
fun Welcome(navigator: NavHostController) {
    val geist =
        FontFamily(
            Font(Res.font.geist_light, FontWeight.Light),
            Font(Res.font.geist_regular, FontWeight.Normal),
            Font(Res.font.geist_medium, FontWeight.Medium),
            Font(Res.font.geist_semibold, FontWeight.SemiBold),
            Font(Res.font.geist_bold, FontWeight.Bold),
        )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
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
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text =
                    buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(),
                        ) {
                            append("Welcome to ")
                        }
                        withStyle(
                            style =
                                SpanStyle(
                                    color = Color.hsl(108f, .95f, .30f),
                                    fontWeight = W700,
                                ),
                        ) {
                            append("DailyAED")
                        }
                    },
                style = MaterialTheme.typography.headlineLarge,
                fontFamily = geist,
                color = Color.hsl(0f, 0f, .9f),
            )
            Text(
                "The easiest way to track your daily money",
                style = MaterialTheme.typography.bodySmall,
                fontFamily = geist,
                color = Color.hsl(0f, 0f, .9f),
            )
        }

        Spacer(modifier = Modifier.height(52.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Button(
                onClick = {
                    navigator.navigate("auth-login")
                },
                shape = RoundedCornerShape(size = 8.dp),
                modifier = Modifier.fillMaxWidth(fraction = .75f),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor = Color.hsl(108f, 1f, .18f),
                        contentColor = Color.White.copy(alpha = 0.9f),
                    ),
            ) {
                Text(
                    text = "Sign in",
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = geist,
                    fontWeight = W600,
                )
            }

            Text(
                text =
                    buildAnnotatedString {
                        withLink(
                            LinkAnnotation.Clickable(
                                tag = "sign-up",
                                styles =
                                    TextLinkStyles(
                                        style =
                                            SpanStyle(
                                                color =
                                                    Color.hsl(
                                                        108f,
                                                        .7f,
                                                        .4f,
                                                    ),
                                                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                                fontWeight = W600,
                                            ),
                                    ),
                                linkInteractionListener = {
                                    navigator.navigate("auth-register")
                                },
                            ),
                        ) {
                            append("Sign up")
                        }
                    },
            )
        }
    }
}
