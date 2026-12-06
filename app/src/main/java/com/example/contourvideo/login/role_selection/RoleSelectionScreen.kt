package com.example.contourvideo.login.role_selection

import android.util.Log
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.R
import com.example.contourvideo.login.role_selection.components.CameraAsPhoneButton
import com.example.contourvideo.login.role_selection.components.WatchVideoButton
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun RoleSelectionScreen() {
    val currentAppColors = LocalAppColors.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 73.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        // Logo
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Contour.Video logo",
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(50.dp))

        // Caption
        Text(
            text = "Выберете роль",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = currentAppColors.captionColor
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Video watching mode
        WatchVideoButton(
            onClick = {
                // TODO: Handle entering to Video Watching mode here...
                Log.e("WatchVideoButton", "On click function not implemented")
            }
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "или",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = currentAppColors.captionColor
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Camera as a phone option
        CameraAsPhoneButton(
            onClick = {
                // TODO: Handle entering to Camera As Phone mode here...
                Log.e("CameraAsPhoneButton", "On click function not implemented")
            }
        )

    }
}

@Preview(showBackground = true)
@Composable
fun RoleSelectionScreenPreview() {
    ContourVideoTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor)
                .padding(horizontal = 30.dp)
        ) {
            Log.d(
                "RoleSelectionScreenPreview",
                "RoleSelectionScreen is running in Preview mode"
            )
            RoleSelectionScreen()
        }
    }
}