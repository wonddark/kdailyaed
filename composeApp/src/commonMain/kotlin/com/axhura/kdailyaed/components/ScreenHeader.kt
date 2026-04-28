package com.axhura.kdailyaed.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.axhura.kdailyaed.data.externalRepository
import dailyaed.composeapp.generated.resources.Res
import dailyaed.composeapp.generated.resources.arrow_left_alt_24px
import dailyaed.composeapp.generated.resources.geist_bold
import dailyaed.composeapp.generated.resources.geist_light
import dailyaed.composeapp.generated.resources.geist_medium
import dailyaed.composeapp.generated.resources.geist_regular
import dailyaed.composeapp.generated.resources.geist_semibold
import dailyaed.composeapp.generated.resources.history_24px
import dailyaed.composeapp.generated.resources.logout_24px
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource

@Composable
fun ScreenHeader(
    heading: String,
    navigator: NavHostController? = null,
    subheading: String? = null,
    bottom: (@Composable () -> Unit)? = null,
    enableBack: Boolean = false,
    enableControls: Boolean = false,
) {
    val geist =
        FontFamily(
            Font(Res.font.geist_light, FontWeight.Light),
            Font(Res.font.geist_regular, FontWeight.Normal),
            Font(Res.font.geist_medium, FontWeight.Medium),
            Font(Res.font.geist_semibold, FontWeight.SemiBold),
            Font(Res.font.geist_bold, FontWeight.Bold),
        )
    val scope = rememberCoroutineScope()

    Spacer(modifier = Modifier.height(8.dp))

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = if (enableBack && navigator !== null) Alignment.CenterVertically else Alignment.Top,
        modifier = Modifier.fillMaxWidth(),
    ) {
        if (enableBack && navigator !== null) {
            OutlinedIconButton(
                onClick = { navigator.popBackStack() },
                colors =
                    IconButtonDefaults.outlinedIconButtonColors(
                        contentColor = Color.hsl(360f, .0f, .75f),
                    ),
                border = BorderStroke(width = 1.dp, color = Color.hsl(360f, .0f, .75f, .35f)),
            ) {
                Icon(
                    painter = painterResource(Res.drawable.arrow_left_alt_24px),
                    contentDescription = "Back",
                    modifier = Modifier.size(size = 18.dp),
                )
            }
        }

        Column(
            modifier = Modifier.weight(weight = 1f),
        ) {
            Text(
                text = heading,
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = geist,
                color = Color.hsl(360f, 0f, .8f),
            )

            if (subheading !== null) {
                Text(
                    text = subheading,
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = geist,
                    color = Color.hsl(161f, .18f, .36f),
                )
            }
            bottom?.invoke()
        }

        if (enableControls) {
            Row {
                OutlinedIconButton(
                    onClick = {
                        scope.launch {
                            externalRepository.logout()
                        }
                    },
                    colors =
                        IconButtonDefaults.outlinedIconButtonColors(
                            contentColor = Color.hsl(360f, .0f, .75f, .5f),
                        ),
                    border =
                        BorderStroke(
                            width = 1.dp,
                            color = Color.hsl(360f, .0f, .75f, .35f),
                        ),
                ) {
                    Icon(
                        painter =
                            painterResource(Res.drawable.logout_24px),
                        contentDescription = "logout",
                        modifier = Modifier.size(size = 18.dp),
                    )
                }
            }
        }
    }

    Spacer(modifier = Modifier.fillMaxWidth().height(height = 36.dp))
}
