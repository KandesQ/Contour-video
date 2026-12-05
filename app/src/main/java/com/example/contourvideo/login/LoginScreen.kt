package com.example.contourvideo.login

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contourvideo.R
import com.example.contourvideo.login.components.LogInButton
import com.example.contourvideo.login.components.LogInWithGoogleButton
import com.example.contourvideo.login.components.TextInputField
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors


@Composable
fun LoginScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 73.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Logo
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Contour.Video logo",
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(50.dp))

        // Email field
        TextInputField(caption = "E-mail", placeholder = "johndoe@gmail.com")

        Spacer(modifier = Modifier.height(15.dp))

        // Password field
        TextInputField(
            caption = "Password",
            placeholder = "Enter your password...",
            isSensitiveText = true
        )

        Spacer(modifier = Modifier.height(60.dp))

        // Log-in with email & password
        LogInButton()

        Spacer(modifier = Modifier.height(20.dp))

        // Log-in with Google account
        LogInWithGoogleButton()
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    ContourVideoTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor)
                .padding(horizontal = 30.dp)
        ) {
            LoginScreen()
        }
    }
}