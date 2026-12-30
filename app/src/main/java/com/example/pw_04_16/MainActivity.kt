package com.example.pw_04_16

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pw_04_16.data.LocationSource
import com.example.pw_04_16.screens.PlantMapScreen
import com.example.pw_04_16.ui.theme.PW_04_16Theme
import com.example.pw_04_16.viewmodel.PlantMapViewModel
import com.example.pw_04_16.viewmodel.PlantMapViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val locationSource = LocationSource(applicationContext)

        setContent {
            PW_04_16Theme {
                val viewModel: PlantMapViewModel = viewModel(
                    factory = PlantMapViewModelFactory(locationSource)
                )

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlantMapScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
