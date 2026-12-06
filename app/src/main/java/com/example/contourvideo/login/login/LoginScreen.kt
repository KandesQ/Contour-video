package com.example.contourvideo.login.login

import android.util.Log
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contourvideo.R
import com.example.contourvideo.login.login.components.LogInButton
import com.example.contourvideo.login.login.components.LogInWithGoogleButton
import com.example.contourvideo.login.login.components.TextInputField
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
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }

        // Logo
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Contour.Video logo",
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(50.dp))

        // Email field
        TextInputField(
            caption = "E-mail",
            placeholder = "johndoe@gmail.com",
            value = email,
            onValueChange = { email = it }
            )

        Spacer(modifier = Modifier.height(15.dp))

        // Password field
        TextInputField(
            caption = "Password",
            placeholder = "Enter your password...",
            value = password,
            onValueChange = { password = it },
            isSensitiveText = true
        )

        Spacer(modifier = Modifier.height(60.dp))

        // Log-in with email & password
        LogInButton(
            onClick = {
                // TODO: Handle Log-in with email & password here...
                Log.e("LogInButton", "On click function not implemented")
            },
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Log-in with Google account
        LogInWithGoogleButton(
            onClick = {
                // TODO: Handle Log-in with Google Account here...
                Log.e("LogInWithGoogleButton", "On click function not implemented")
            },
        )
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