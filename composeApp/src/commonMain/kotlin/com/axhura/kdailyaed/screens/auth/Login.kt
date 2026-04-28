package com.axhura.kdailyaed.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight.Companion.W500
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.axhura.kdailyaed.components.Input
import com.axhura.kdailyaed.components.ScreenHeader

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Login(navigator: NavHostController) {
    val vm = viewModel<AuthVM>()
    val uiState by vm.uiState.collectAsStateWithLifecycle()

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
        horizontalAlignment = Alignment.Start,
    ) {
        ScreenHeader(
            heading = "Sign in",
            subheading = "Access to your account to track your money",
        )

        Spacer(modifier = Modifier.height(height = 36.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (uiState.isWrongCredentials) {
                Text(
                    text = "Wrong credentials",
                    style = MaterialTheme.typography.bodyMedium,
                    color =
                        Color.hsl(
                            hue = 0f,
                            saturation = 1f,
                            lightness = .71f,
                        ),
                )
            }

            Input(
                value = uiState.email,
                onChange = {
                    vm.updateEmail(value = it)
                },
                placeholder = "Type your email",
                keyboardOptions =
                    KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next,
                    ),
            )

            Input(
                value = uiState.pass,
                onChange = {
                    vm.updatePass(value = it)
                },
                placeholder = "Type your password",
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions =
                    KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done,
                    ),
                keyboardActions =
                    KeyboardActions(onDone = {
                        vm.login()
                    }),
            )
        }

        Spacer(modifier = Modifier.height(height = 24.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Button(
                onClick = {
                    vm.login()
                },
                shape = RoundedCornerShape(size = 8.dp),
                modifier = Modifier.fillMaxWidth(),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor = Color.hsl(108f, 1f, .18f),
                        contentColor = Color.White.copy(alpha = 0.9f),
                    ),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement =
                        Arrangement
                            .spacedBy(
                                space = 8.dp,
                                alignment = Alignment.CenterHorizontally,
                            ),
                ) {
                    if (uiState.isLoading) {
                        CircularProgressIndicator(
                            modifier =
                                Modifier
                                    .size(size = 14.dp),
                            color = Color.hsl(0f, 0f, .9f),
                            strokeWidth = 2.dp,
                        )
                    }

                    Text(
                        "Sign in",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = W500,
                    )
                }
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
