package com.example.contourvideo.login.live_stream.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun ShareQRCodeButton(
    onClick: () -> Unit
) {
    val currentAppColors = LocalAppColors.current

    Button(
        onClick = onClick,
        contentPadding = PaddingValues(
            horizontal = 50.dp,
            vertical = 15.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = currentAppColors.buttonSecondaryColor
        )
    ) {
        Text(
            text = "Поделиться QR-кодом",
            fontSize = 14.sp,
            fontWeight = FontWeight.Light,
            color = currentAppColors.textSecondaryColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ShareQRCodeButtonPreview() {
    ContourVideoTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ShareQRCodeButton(
                onClick = {
                    Log.i("ShareQRCodeButton", "Preview mode enabled. Using mock onClick() function")
                    Log.i("ShareQRCodeButton", "ShareQRCodeButton clicked")
                }
            )
        }
    }
}