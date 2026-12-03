package com.example.contourvideo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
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
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val currentThemeColors = LocalAppColors.current

    Text(
        text = "Hello $name!",
        fontSize = 22.sp,
        fontWeight = FontWeight.Normal,
        modifier = modifier,
        color = currentThemeColors.textPrimaryColor
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ContourVideoTheme {
        Greeting("Android")
    }
}