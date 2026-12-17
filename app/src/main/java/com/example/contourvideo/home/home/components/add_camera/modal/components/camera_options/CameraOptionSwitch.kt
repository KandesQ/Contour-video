package com.example.contourvideo.home.home.components.add_camera.modal.components.camera_options

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.ui.theme.LocalAppColors

@Composable
fun CameraOptionSwitch(
    caption: String,
    selectedOption: Int,
    onSelectedOptionChange: (Int) -> Unit
) {
    val currentAppThemeColors = LocalAppColors.current

    Column(

    ) {
        // Caption
        Text(
            modifier = Modifier
                .padding(
                    start = 20.dp
                ),
            text = caption,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = currentAppThemeColors.captionColor
        )

        Spacer(Modifier.height(10.dp))

        // Option switcher
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .background(
                    color = currentAppThemeColors.buttonSecondaryColor,
                    shape = RoundedCornerShape(30.dp)
                )
        ) {
            val cameraOptions = CameraOptions.entries

            cameraOptions.forEachIndexed { index, cameraOption ->
                SegmentedButton(
                    modifier = Modifier.fillMaxHeight(),
                    selected = selectedOption == index,
                    onClick = { onSelectedOptionChange(index) },
                    icon = {},
                    colors = SegmentedButtonDefaults.colors(
                        activeContainerColor = currentAppThemeColors.buttonPrimaryColor,
                        inactiveContainerColor = Color.Transparent,
                        activeBorderColor = Color.Transparent,
                        inactiveBorderColor = Color.Transparent,
                    ),
                    shape = if (selectedOption == index)
                        RoundedCornerShape(30.dp)
                    else
                        SegmentedButtonDefaults.itemShape(
                            index = index,
                            count = cameraOptions.size
                        ),
                ) {
                    Text(
                        text = cameraOption.title,
                        fontSize = 14.sp,
                        color = if (selectedOption == index)
                            currentAppThemeColors.textPrimaryColor
                        else
                            currentAppThemeColors.textSecondaryColor,
                        fontWeight = if (selectedOption == index)
                            FontWeight.Medium
                        else
                            FontWeight.Light
                    )
                }
            }
        }
    }
}