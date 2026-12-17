package com.example.contourvideo.home.home.components.add_camera.modal.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun TextInputField(
    caption: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    val currentThemeColors = LocalAppColors.current

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Caption
        Text(
            modifier = Modifier.padding(start = 20.dp),
            color = currentThemeColors.captionColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            text = caption
        )

        // Input
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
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
                    if (value.isEmpty()) {

                        // Placeholder
                        Text(
                            text = placeholder,
                            color = currentThemeColors.textSecondaryColor,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Normal
                        )
                    }

                    innerTextField()
                }
            }
        )
    }
}