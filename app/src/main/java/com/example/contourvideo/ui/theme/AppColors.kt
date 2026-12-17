package com.example.contourvideo.ui.theme

import androidx.compose.ui.graphics.Color

data class AppColors(
    val backgroundColor: Color,
    val captionColor: Color,
    val inputFieldColor: Color,
    val textPrimaryColor: Color,
    val textSecondaryColor: Color,
    val buttonPrimaryColor: Color,
    val buttonSecondaryColor: Color,
    val iconPrimaryColor: Color
)

val AppColorsDarkTheme = AppColors(
    backgroundColor = BackgroundColorDark,
    captionColor = CaptionColorDark,
    inputFieldColor = InputFieldColorDark,
    textPrimaryColor = PrimaryTextColorDark,
    textSecondaryColor = SecondaryTextColorDark,
    buttonPrimaryColor = PrimaryButtonColorDark,
    buttonSecondaryColor = SecondaryButtonColorDark,
    iconPrimaryColor = PrimaryIconColorDark
)

val AppColorsLightTheme = AppColors(
    backgroundColor = BackgroundColorLight,
    captionColor = CaptionColorLight,
    inputFieldColor = InputFieldColorLight,
    textPrimaryColor = PrimaryTextColorLight,
    textSecondaryColor = SecondaryTextColorLight,
    buttonPrimaryColor = PrimaryButtonColorLight,
    buttonSecondaryColor = SecondaryButtonColorLight,
    iconPrimaryColor = PrimaryIconColorLight
)
