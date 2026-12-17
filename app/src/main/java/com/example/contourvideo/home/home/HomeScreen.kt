package com.example.contourvideo.home.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contourvideo.R
import com.example.contourvideo.home.home.components.TopBarMenu
import com.example.contourvideo.home.home.components.add_camera.AddCameraButton
import com.example.contourvideo.home.home.components.add_camera.modal.AddCameraModal
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun HomeScreen() {
    var showAddCameraModal by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 20.dp)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // User profile
        TopBarMenu(
            // TODO: get user profile from server
            userPhoto = painterResource(R.drawable.mock_profile_photo),
            // TODO: get username from server
            username = "Евгений",
            hasNotifications = true
        )

        Spacer(Modifier.height(20.dp))

        // Add new camera
        AddCameraButton(
            onClick = {
                showAddCameraModal = true
            }
        )

        // New camera modal
        if (showAddCameraModal) {
            AddCameraModal(
                onDismiss = {
                    showAddCameraModal = false
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    ContourVideoTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor)
                .padding(horizontal = 30.dp)
        ) {
            Log.w(
                "HomeScreen",
                "HomeScreen is running in Preview mode"
            )
            HomeScreen()
        }
    }
}
