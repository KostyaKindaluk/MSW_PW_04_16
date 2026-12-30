package com.example.pw_04_16.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.pw_04_16.data.BiogasPlant
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.GoogleMapComposable
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun PlantMap(
    plants: List<BiogasPlant>,
    selectedPlant: BiogasPlant?,
    hasPermission: Boolean,
    onSelect: (BiogasPlant) -> Unit,
    modifier: Modifier = Modifier
) {
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(49.0, 31.0), 5f)
    }

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState,
        properties = MapProperties(isMyLocationEnabled = hasPermission)
    ) {
        LaunchedEffect(selectedPlant) {
            if (selectedPlant != null) {
                val position = LatLng(selectedPlant.latitude, selectedPlant.longitude)
                cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(position, 8f))
            }
        }

        for (plant in plants) {
            key(plant.id) {
                PlantMarker(plant, plant == selectedPlant, onSelect)
            }
        }
    }
}

@Composable
@GoogleMapComposable
private fun PlantMarker(plant: BiogasPlant, isSelected: Boolean, onSelect: (BiogasPlant) -> Unit) {
    val markerState = remember { MarkerState(LatLng(plant.latitude, plant.longitude)) }
    val color = if (isSelected) BitmapDescriptorFactory.HUE_GREEN else BitmapDescriptorFactory.HUE_RED

    Marker(
        state = markerState,
        title = plant.name,
        snippet = "${plant.type.title}. ${plant.description}",
        icon = BitmapDescriptorFactory.defaultMarker(color),
        onClick = {
            onSelect(plant)
            false
        }
    )

    LaunchedEffect(isSelected) {
        if (isSelected) {
            markerState.showInfoWindow()
        }
    }
}
