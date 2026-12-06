package com.example.contourvideo.login.login.components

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun LogInButton(
    onClick: () -> Unit
) {
    val currentAppColors = LocalAppColors.current

    Button(
        onClick = onClick,
        contentPadding = PaddingValues(
            top = 15.dp,
            bottom = 15.dp,
            start = 78.dp,
            end = 78.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = currentAppColors.buttonPrimaryColor
        )
    ) {
        Text(
            text = "Log-in",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            // Both light & dark themes have white "Log-in" text color
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LogInButtonPreview() {
    ContourVideoTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            LogInButton(
                onClick = {
                    Log.i("LogInButton", "Preview mode enabled. Using mock onClick() function")
                    Log.i("LogInButton", "LogInButton clicked")
                }
            )
        }
    }
}