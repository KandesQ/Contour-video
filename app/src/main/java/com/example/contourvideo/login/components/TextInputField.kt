package com.example.contourvideo.login.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun TextInputField(caption: String, placeholder: String, isSensitiveText: Boolean = false) {
    val currentThemeColors = LocalAppColors.current

    var text by remember { mutableStateOf("") }

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Caption
        Text(
            modifier = Modifier.padding(start = 20.dp),
            color = currentThemeColors.textSecondaryColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            text = caption
        )

        // Input
        BasicTextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = if (isSensitiveText) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            textStyle = TextStyle(
                color = currentThemeColors.textPrimaryColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            ),
            cursorBrush = SolidColor(currentThemeColors.textPrimaryColor),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = currentThemeColors.inputFieldColor,
                            shape = RoundedCornerShape(30.dp)
                        )
                        .padding(
                            horizontal = 20.dp,
                            vertical = 16.dp
                        )
                ) {
                    if (text.isEmpty()) {

                        // Placeholder
                        Text(
                            text = placeholder,
                            color = currentThemeColors.textSecondaryColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Normal
                        )
                    }

                    innerTextField()
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TextInputFieldPreview() {
    ContourVideoTheme {
        Column(
            modifier = Modifier.fillMaxSize().background(color = LocalAppColors.current.backgroundColor),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            TextInputField(caption = "E-mail", placeholder = "johndoe@gmail.com")
        }
    }
}