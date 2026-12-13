package com.example.contourvideo.home.home.components

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.R
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun UserProfile() {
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
                painter = painterResource(R.drawable.todelete_profile_picture),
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
                    append("Евгений")
                }
                append("!")
            },
            fontSize = 16.sp,
            color = currentAppColors.textPrimaryColor
        )
    }
}