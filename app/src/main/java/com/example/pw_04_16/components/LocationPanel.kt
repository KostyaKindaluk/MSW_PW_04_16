package com.example.pw_04_16.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.LatLng

@Composable
fun LocationPanel(
    hasPermission: Boolean,
    location: LatLng?,
    onRequestPermission: () -> Unit
) {
    if (!hasPermission) {
        Column {
            ErrorMessage("Немає дозволу на визначення геолокації")
            Button(onClick = onRequestPermission, modifier = Modifier.fillMaxWidth()) {
                Text("Надати дозвіл")
            }
        }
    } else if (location == null) {
        Text("Визначення вашої позиції...")
    } else {
        Text(String.format("Ваша позиція: %.4f; %.4f", location.latitude, location.longitude))
    }
}
