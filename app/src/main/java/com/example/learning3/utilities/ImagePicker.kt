//package com.example.learning3.utilities
//
//import android.Manifest
//import android.content.Context
//import android.content.pm.PackageManager
//import android.net.Uri
//import android.os.Build
//import androidx.activity.compose.rememberLauncherForActivityResult
//import androidx.activity.result.PickVisualMediaRequest
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.remember
//import androidx.compose.ui.platform.LocalContext
//import androidx.core.content.ContextCompat
//import androidx.core.content.FileProvider
//import java.io.File
//
//object ImagePicker {
//
//    @Composable
//    fun rememberImagePicker(
//        onImageSelected: (Uri) -> Unit
//    ): () -> Unit {
//        val context = LocalContext.current
//
//        // Загрузка изображения из галереи
//        val pickImageLauncher = rememberLauncherForActivityResult(
//            ActivityResultContracts.PickVisualMedia()
//        ) { uri ->
//            uri?.let { onImageSelected(it) }
//        }
//
//        // Запрос разрешения
//        val permissionLauncher = rememberLauncherForActivityResult(
//            ActivityResultContracts.RequestPermission()
//        ) { isGranted ->
//            if (isGranted) {
//                pickImageLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
//            }
//        }
//
//        return {
//            val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
//                Manifest.permission.READ_MEDIA_IMAGES
//            } else {
//                Manifest.permission.READ_EXTERNAL_STORAGE
//            }
//
//            if (ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED) {
//                pickImageLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
//            } else {
//                permissionLauncher.launch(permission)
//            }
//        }
//    }
//}