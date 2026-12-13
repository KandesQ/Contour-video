package com.example.contourvideo.home.home.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.contourvideo.R
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun NotificationsButton() {
    val currentAppColors = LocalAppColors.current

    Box(
        modifier = Modifier
            .size(35.dp)
            .clip(CircleShape)
            .background(color = currentAppColors.buttonPrimaryColor)
            .clickable(onClick = {
                // TODO: implement navigation to Notifications page here...
                Log.e("TopMenuBar", "TopMenuBar notification button onClick() not implemented")
            }),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.bell),
            contentDescription = "Notifications",
            tint = currentAppColors.textPrimaryColor,
            modifier = Modifier
                .width(15.dp)
                .height(19.dp)
        )
    }
}