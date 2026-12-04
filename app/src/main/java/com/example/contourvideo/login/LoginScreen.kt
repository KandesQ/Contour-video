package com.example.contourvideo.login

import androidx.compose.foundation.Image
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
import com.example.contourvideo.login.components.TextInputField
import com.example.contourvideo.ui.theme.ContourVideoTheme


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
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    ContourVideoTheme {
        LoginScreen()
    }
}