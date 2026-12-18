package com.example.contourvideo.home.home.components.add_camera.modal

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contourvideo.home.home.components.add_camera.modal.components.camera_options.CameraOptionSwitch
import com.example.contourvideo.home.home.components.add_camera.modal.components.TextInputField
import com.example.contourvideo.home.home.components.add_camera.modal.components.camera_brand.ChooseCameraBrandButton
import com.example.contourvideo.ui.theme.LocalAppColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCameraModal(
    onDismiss: () -> Unit
) {
    val currentAppColors = LocalAppColors.current

    var cameraName by remember { mutableStateOf("") }
    var selectedCameraMethod by remember { mutableIntStateOf(0) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = currentAppColors.backgroundColor,
        shape = RoundedCornerShape(50.dp),
        dragHandle = {
            Box {
                BottomSheetDefaults.DragHandle(
                    width = 50.dp,
                    height = 3.dp,
                    color = Color(0xFFD7D7D7)
                )
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 30.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Добавить камеру",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = currentAppColors.textPrimaryColor
            )

            Spacer(Modifier.height(28.dp))

            // Camera name input
            TextInputField(
                caption = "Название камеры",
                placeholder = "Камера_1...",
                value = cameraName,
                onValueChange = { cameraName = it }
            )

            Spacer(Modifier.height(15.dp))

            // Camera method switch
            CameraOptionSwitch(
                caption = "Выберите способ транляции",
                selectedOption = selectedCameraMethod,
                onSelectedOptionChange = { selectedCameraMethod = it }
            )

            Spacer(Modifier.height(15.dp))

            // Choose camera brand
            ChooseCameraBrandButton(
                cameraBrands = listOf()
            )
        }
    }
}