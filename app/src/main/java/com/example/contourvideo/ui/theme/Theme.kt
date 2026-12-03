package com.example.contourvideo.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

var LocalAppColors = staticCompositionLocalOf {
    AppColorsDarkTheme
}

@Composable
fun ContourVideoTheme(
    content: @Composable () -> Unit
) {
    val colors = if (isSystemInDarkTheme()) {
        AppColorsDarkTheme
    } else {
        AppColorsLightTheme
    }

    CompositionLocalProvider(
        LocalAppColors provides colors
    ) {
        MaterialTheme(
            typography = Typography,
            content = content
        )
    }
}