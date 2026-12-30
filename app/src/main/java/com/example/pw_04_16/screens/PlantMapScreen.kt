package com.example.pw_04_16.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pw_04_16.components.FilterPanel
import com.example.pw_04_16.components.LocationPanel
import com.example.pw_04_16.components.PlantCard
import com.example.pw_04_16.components.PlantMap
import com.example.pw_04_16.components.ScreenTitle
import com.example.pw_04_16.data.BiogasPlant
import com.example.pw_04_16.viewmodel.PlantMapViewModel

@Composable
fun PlantMapScreen(viewModel: PlantMapViewModel, modifier: Modifier = Modifier) {
    val plants by viewModel.plants.collectAsState()
    val selectedPlant by viewModel.selectedPlant.collectAsState()
    val hasPermission by viewModel.hasPermission.collectAsState()

    val permissions = arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    )
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) {
        viewModel.updatePermission()
    }

    LaunchedEffect(Unit) {
        if (!hasPermission) {
            permissionLauncher.launch(permissions)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        ScreenTitle("Карта біогазових установок")

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isLargeScreen = maxWidth > 600.dp

            if (isLargeScreen) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    PlantList(
                        plants, selectedPlant, hasPermission, viewModel,
                        { permissionLauncher.launch(permissions) }, Modifier.weight(1f)
                    )
                    PlantMap(
                        plants = plants,
                        selectedPlant = selectedPlant,
                        hasPermission = hasPermission,
                        onSelect = { viewModel.selectPlant(it) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                }
            } else {
                Column {
                    PlantMap(
                        plants = plants,
                        selectedPlant = selectedPlant,
                        hasPermission = hasPermission,
                        onSelect = { viewModel.selectPlant(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                    )
                    PlantList(
                        plants, selectedPlant, hasPermission, viewModel,
                        { permissionLauncher.launch(permissions) }, Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun PlantList(
    plants: List<BiogasPlant>,
    selectedPlant: BiogasPlant?,
    hasPermission: Boolean,
    viewModel: PlantMapViewModel,
    onRequestPermission: () -> Unit,
    modifier: Modifier
) {
    val filter by viewModel.filter.collectAsState()
    val userLocation by viewModel.userLocation.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(selectedPlant) {
        val index = plants.indexOf(selectedPlant)
        if (index != -1) {
            listState.animateScrollToItem(index + 1)
        }
    }

    LazyColumn(state = listState, modifier = modifier) {
        item {
            Column {
                LocationPanel(hasPermission, userLocation, onRequestPermission)
                FilterPanel(filter, { viewModel.onFilterChange(it) }, { viewModel.resetFilter() })
                Text("Знайдено: ${plants.size}", fontWeight = FontWeight.Medium)
            }
        }
        items(plants, key = { it.id }) { plant ->
            PlantCard(
                plant = plant,
                isSelected = plant == selectedPlant,
                onClick = { viewModel.selectPlant(plant) }
            )
        }
    }
}
