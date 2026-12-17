package com.example.contourvideo.home.home.components.add_camera.modal.components.camera_brand

import android.widget.Space
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.R
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun ChooseCameraBrandButton() {
    val currentAppThemeColors = LocalAppColors.current

    var isExpanded by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        label = "Arrow rotation"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        // Caption
        Text(
            modifier = Modifier
                .padding(
                    start = 20.dp
                ),
            text = "Выбор бренда",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = currentAppThemeColors.captionColor
        )

        Spacer(Modifier.height(10.dp))

        // Drop down menu button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = currentAppThemeColors.buttonPrimaryColor,
                    shape = RoundedCornerShape(30.dp)
                )
                .clickable(
                    onClick = { isExpanded = !isExpanded }
                )
                .padding(
                    horizontal = 20.dp,
                    vertical = 16.dp
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Список брендов",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = currentAppThemeColors.textPrimaryColor
            )

            Icon(
                painter = painterResource(R.drawable.ic_arrow_down),
                contentDescription = "Arrow down",
                tint = currentAppThemeColors.iconPrimaryColor,
                modifier = Modifier
                    .size(
                        width = 10.dp,
                        height = 7.dp
                    )
                    .graphicsLayer(rotationX = rotation)
            )
        }
    }
}