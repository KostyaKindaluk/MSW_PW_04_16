package com.example.pw_04_16.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pw_04_16.data.BiogasPlant

@Composable
fun PlantCard(
    plant: BiogasPlant,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        colors = if (isSelected) {
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        } else {
            CardDefaults.cardColors()
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(plant.name, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(plant.description)
            InfoRow("Тип:", plant.type.title)
            InfoRow("Стан:", plant.status.title)
            InfoRow("Потужність:", String.format("%.0f кВт", plant.power))
        }
    }
}
