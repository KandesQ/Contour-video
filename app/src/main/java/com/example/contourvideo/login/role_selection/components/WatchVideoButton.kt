package com.example.contourvideo.login.role_selection.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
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
fun WatchVideoButton(
    onClick: () -> Unit
) {
    val currentAppColors = LocalAppColors.current

    Button(
        onClick = onClick,
        contentPadding = PaddingValues(
            top = 15.dp,
            bottom = 15.dp,
            start = 42.dp,
            end = 42.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = currentAppColors.buttonPrimaryColor
        )
    ) {
        Text(
            text = "Просмотр видео",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = currentAppColors.textPrimaryColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WatchVideoButtonPreview() {
    ContourVideoTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            WatchVideoButton(
                onClick = {
                    Log.i("VideoWatchingButton", "Preview mode enabled. Using mock onClick() function")
                    Log.i("VideoWatchingButton", "VideoWatchingButton clicked")
                }
            )
        }
    }
}