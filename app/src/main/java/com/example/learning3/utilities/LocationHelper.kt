package com.example.learning3.utilities

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.tasks.Task

object LocationHelper {

    @Composable
    fun rememberLocationRequester(
        onLocationReceived: (String) -> Unit
    ): () -> Unit {
        val context = LocalContext.current

        val locationLauncher = rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            if (isGranted) getRealLocation(context, onLocationReceived)
        }

        return {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                getRealLocation(context, onLocationReceived)
            } else {
                locationLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }

    private fun getRealLocation(context: Context, onLocationReceived: (String) -> Unit) {
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            if (location != null) {
                val lat = location.latitude
                val lon = location.longitude
                onLocationReceived("\n\n📍 Координаты: ${String.format("%.6f", lat)}°, ${String.format("%.6f", lon)}°")
            } else {
                onLocationReceived("\n\n📍 Не удалось получить координаты")
            }
        }.addOnFailureListener {
            onLocationReceived("\n\n📍 Ошибка получения координат")
        }
    }
}