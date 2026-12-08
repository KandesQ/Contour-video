package com.example.contourvideo.login.live_stream

import android.util.Log
import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.login.live_stream.components.QRCode
import com.example.contourvideo.login.live_stream.components.ShareQRCodeButton
import com.example.contourvideo.login.live_stream.components.StartStreamButton
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun LiveStreamScreen() {
    val currentAppColors = LocalAppColors.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 161.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Username
        Text(
            // TODO: replace with real username
            text = "User name",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = currentAppColors.textPrimaryColor
        )

        Spacer(modifier = Modifier.height(18.dp))

        // QRCode
        QRCode()

        Spacer(modifier = Modifier.height(20.dp))

        // Share QRCode
        ShareQRCodeButton(
            // TODO: implement sharing QR-code
            onClick = {
                Log.e("ShareQRCodeButton", "ShareQRCodeButton onclick() not implemented")
            }
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Start stream
        StartStreamButton(
            // TODO: implement starting stream
            onClick = {
                Log.e("StartStreamButton", "StartStreamButton onclick() not implemented")
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LiveStreamScreenPreview() {
    ContourVideoTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor)
                .padding(horizontal = 30.dp)
        ) {
            LiveStreamScreen()
        }
    }
}