package com.example.pw_04_16.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pw_04_16.data.BiogasPlant
import com.example.pw_04_16.data.LocationSource
import com.example.pw_04_16.data.PlantFilter
import com.example.pw_04_16.data.filterAndSort
import com.example.pw_04_16.data.getBiogasPlants
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn

class PlantMapViewModel(private val locationSource: LocationSource) : ViewModel() {
    private val allPlants = MutableStateFlow(getBiogasPlants())

    private val _filter = MutableStateFlow(PlantFilter())
    val filter: StateFlow<PlantFilter> = _filter.asStateFlow()

    val plants: StateFlow<List<BiogasPlant>> = combine(allPlants, _filter) { plants, filter ->
        filterAndSort(plants, filter)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedPlant = MutableStateFlow<BiogasPlant?>(null)
    val selectedPlant: StateFlow<BiogasPlant?> = _selectedPlant.asStateFlow()

    private val _hasPermission = MutableStateFlow(locationSource.hasPermission())
    val hasPermission: StateFlow<Boolean> = _hasPermission.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val userLocation: StateFlow<LatLng?> = _hasPermission
        .flatMapLatest { allowed ->
            if (allowed) locationSource.getLocationFlow() else flowOf(null)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun updatePermission() {
        _hasPermission.value = locationSource.hasPermission()
    }

    fun onFilterChange(filter: PlantFilter) {
        _filter.value = filter
    }

    fun resetFilter() {
        _filter.value = PlantFilter()
    }

    fun selectPlant(plant: BiogasPlant) {
        _selectedPlant.value = plant
    }
}
