package com.example.contourvideo.home.home.components

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.R
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun TopBarMenu(
    userPhoto: Painter,
    username: String,
    hasNotifications: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Profile
        UserProfile(
            username = username,
            userPhoto = userPhoto
        )

        // Notifications
        NotificationsButton(hasNotifications)
    }
}

@Composable
fun NotificationsButton(
    hasNotifications: Boolean
) {
    val currentAppColors = LocalAppColors.current

    Box(
        modifier = Modifier
            .size(35.dp)
    ) {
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

        // Notifications indicator
        if (hasNotifications) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .align(Alignment.TopEnd)
                    .offset(y = 3.dp)
                    .background(Color.Red, CircleShape)
            )
        }
    }
}

@Composable
fun UserProfile(
    username: String,
    userPhoto: Painter
) {
    val currentAppColors = LocalAppColors.current

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Profile button
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .clickable(onClick = {
                    // TODO: implement navigation to profile screen here...
                    Log.e("TopMenuBar", "Profile picture onClick() not implemented")
                }),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = userPhoto,
                contentDescription = "Profile photo",
                modifier = Modifier
                    .size(50.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.width(15.dp))

        // Greetings
        Text(
            text = buildAnnotatedString {
                append("Привет, ")
                withStyle(SpanStyle(fontWeight = FontWeight.SemiBold)) {
                    append(username)
                }
                append("!")
            },
            fontSize = 16.sp,
            color = currentAppColors.textPrimaryColor
        )
    }
}


@Preview(showBackground = true)
@Composable
fun TopBarMenuPreview() {
    ContourVideoTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor)
                .padding(horizontal = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val mockProfilePhoto = R.drawable.mock_profile_photo

            TopBarMenu(
                userPhoto = painterResource(mockProfilePhoto),
                username = "Евгений",
                hasNotifications = true
            )
        }
    }
}