package com.example.contourvideo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.contourvideo.login.login.LoginScreen
import com.example.contourvideo.login.role_selection.RoleSelectionScreen
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContourVideoTheme {
                val currentThemeColors = LocalAppColors.current

                Scaffold(modifier = Modifier.fillMaxSize(), containerColor = currentThemeColors.backgroundColor) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(horizontal = 30.dp)
                    ) {
                        RoleSelectionScreen()
                    }
                }
            }
        }
    }
}