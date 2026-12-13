package com.example.contourvideo.home.home.components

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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.R
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun CameraLiveView(
    cameraName: String,
    isCameraOnline: Boolean
) {
    val currentAppColors = LocalAppColors.current

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(color = currentAppColors.inputFieldColor)
    ) {
        // Live view
        // TODO: replace this mock with streaming video
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.mock_live_view),
                contentDescription = "Mock Live view from camera",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp),
                contentScale = ContentScale.Crop
            )

            // Expand button
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 16.dp, bottom = 16.dp)
                    .size(30.dp)
                    .background(
                        color = currentAppColors.buttonPrimaryColor,
                        shape = CircleShape
                    )
                    .clickable(onClick = {}),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_expand),
                    contentDescription = "Expand live view",
                    tint = currentAppColors.textPrimaryColor,
                    modifier = Modifier
                        .size(14.dp)
                )
            }
        }

        Spacer(Modifier.height(15.dp))

        // Camera name & status
        CameraInfo(
            cameraName = cameraName,
            isCameraOnline = isCameraOnline
        )

        Spacer(Modifier.height(15.dp))

        // Camera controls
        val cameraControlsData = listOf(
            // TODO: replace these mock click handlers with real ones
            Triple("Открыть", R.drawable.ic_open) {},
            Triple("Запись", R.drawable.ic_record) {},
            Triple("События", R.drawable.ic_clock) {},
            Triple("Настройки", R.drawable.ic_settings) {}
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            cameraControlsData.forEach { (title, icon, onClick) ->
                CameraControl(
                    title = title,
                    icon = painterResource(icon),
                    onClick = onClick
                )
            }
        }

        Spacer(Modifier.height(18.dp))
    }
}

@Composable
fun CameraInfo(
    cameraName: String,
    isCameraOnline: Boolean
) {
    val currentAppColors = LocalAppColors.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Camera title
        Text(
            text = cameraName,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            color = currentAppColors.textPrimaryColor
        )

        // Camera status
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier
                .clip(RoundedCornerShape(5.dp))
                .width(2.dp)
                .height(13.dp)
                .background(color = if (isCameraOnline) {
                    Color.Green
                } else {
                    Color.Red
                })
            )

            Spacer(Modifier.width(5.dp))

            Text(
                text = "Онлайн",
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = currentAppColors.textPrimaryColor
            )
        }
    }
}

@Composable
fun CameraControl(
    icon: Painter,
    onClick: () -> Unit,
    title: String
) {
    val currentAppColors = LocalAppColors.current

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Control button
        Box(
            modifier = Modifier
                .size(35.dp)
                .clip(CircleShape)
                .background(color = currentAppColors.buttonPrimaryColor)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = icon,
                contentDescription = "Control icon",
                tint = currentAppColors.textPrimaryColor,
                modifier = Modifier
                    .size(17.dp)
            )
        }

        Spacer(Modifier.height(5.dp))

        // Control title
        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = currentAppColors.textPrimaryColor
        )
    }
}


@Preview(showBackground = true)
@Composable
fun CameraLiveViewPreview() {
    ContourVideoTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor)
                .padding(horizontal = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CameraLiveView(
                isCameraOnline = true,
                cameraName = "Камера 1"
            )
        }
    }
}