package com.example.pw_04_16.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pw_04_16.data.LocationSource

class PlantMapViewModelFactory(private val locationSource: LocationSource) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PlantMapViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PlantMapViewModel(locationSource) as T
        }
        throw IllegalArgumentException("Невідомий клас ViewModel")
    }
}
