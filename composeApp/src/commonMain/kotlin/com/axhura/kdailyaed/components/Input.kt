package com.axhura.kdailyaed.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun Input(
    value: String,
    onChange: (value: String) -> Unit,
    placeholder: String = "",
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true,
    maxLines: Int = 1,
    minLines: Int = 1,
) {
    TextField(
        value = value,
        onValueChange = {
            onChange(it)
        },
        placeholder = {
            Text(
                text = placeholder,
                color = Color.White.copy(alpha = 0.5f),
            )
        },
        shape = RoundedCornerShape(size = 12.dp),
        colors =
            TextFieldDefaults.colors(
                unfocusedContainerColor =
                    Color.hsl(
                        158f,
                        .27f,
                        .13f,
                    ),
                focusedContainerColor =
                    Color.hsl(
                        158f,
                        .27f,
                        .15f,
                    ),
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedTextColor = Color.hsl(147f, 1f, .98f, .9f),
                focusedTextColor = Color.hsl(147f, 1f, .98f),
            ),
        modifier =
            Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color =
                        Color.hsl(
                            158f,
                            .27f,
                            .15f,
                        ),
                    shape = RoundedCornerShape(size = 12.dp),
                ),
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        singleLine = singleLine,
        minLines = minLines,
        maxLines = maxLines,
    )
}
