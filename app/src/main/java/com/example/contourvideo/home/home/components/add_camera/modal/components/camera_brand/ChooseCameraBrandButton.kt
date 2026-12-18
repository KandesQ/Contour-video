package com.example.contourvideo.home.home.components.add_camera.modal.components.camera_brand

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.R
import com.example.contourvideo.home.home.components.add_camera.modal.components.camera_brand.models.CameraBrand
import com.example.contourvideo.home.home.components.add_camera.modal.components.camera_brand.models.CameraModel
import com.example.contourvideo.ui.theme.ContourVideoTheme
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun ChooseCameraBrandButton(
    cameraBrands: List<CameraBrand>,
//    selectedCameraModel: CameraModel?,
//    onModelSelected: (CameraBrand, CameraModel) -> Unit
) {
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

        // Brand menu button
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

        Spacer(Modifier.height(5.dp))

        // Brand menu
        if (isExpanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = currentAppThemeColors.buttonPrimaryColor,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .verticalScroll(rememberScrollState())
            ) {
                cameraBrands.forEach { brand ->
                    // Camera brand name
                    Text(
                        text = brand.name,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = currentAppThemeColors.captionColor,
                        modifier = Modifier
                            .padding(
                                start = 20.dp,
                                top = 11.dp
                            )
                    )

                    // Horizontal line
                    HorizontalDivider(
                        modifier = Modifier
                            .padding(
                                top = 13.dp
                            ),
                        color = currentAppThemeColors.secondaryElementsColor
                    )

                    // Camera model names
                    brand.cameraModels.forEachIndexed { index, cameraModel ->
                        Text(
                            text = cameraModel.name,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = currentAppThemeColors.captionColor,
                            modifier = Modifier
                                .padding(
                                    start = 50.dp,
                                    top = if (index == 0) 12.dp else 22.dp,
                                    bottom = if (index == brand.cameraModels.lastIndex) 12.dp else 0.dp
                                )
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChooseCameraBrandButtonPreview() {
    ContourVideoTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = LocalAppColors.current.backgroundColor)
                .padding(horizontal = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val mockCameraBrands = listOf(
                CameraBrand(
                    id = "1",
                    name = "Hikvision",
                    cameraModels = listOf(
                        CameraModel("1", "DS-2CD2043G2-I"),
                        CameraModel("2", "DS-2CD2143G2-I"),
                        CameraModel("3", "DS-2CD2347G2-LU")
                    )
                ),
                CameraBrand(
                    id = "2",
                    name = "Dahua",
                    cameraModels = listOf(
                        CameraModel("4", "IPC-HFW2431S-S-S2"),
                        CameraModel("5", "IPC-HDW3441T-ZS"),
                        CameraModel("6", "IPC-HFW5442E-ZE")
                    )
                )
            )

            ChooseCameraBrandButton(
                cameraBrands = mockCameraBrands
            )
        }
    }
}