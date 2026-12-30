package com.example.pw_04_16.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pw_04_16.data.PlantFilter
import com.example.pw_04_16.data.PlantStatus
import com.example.pw_04_16.data.PlantType
import com.example.pw_04_16.data.SortType
import com.example.pw_04_16.data.checkPower

@Composable
fun FilterPanel(
    filter: PlantFilter,
    onFilterChange: (PlantFilter) -> Unit,
    onReset: () -> Unit
) {
    Column {
        OptionButtons(
            title = "Тип:",
            options = listOf("Усі") + PlantType.entries.map { it.title },
            selectedIndex = filter.type?.let { it.ordinal + 1 } ?: 0,
            onSelect = { onFilterChange(filter.copy(type = PlantType.entries.getOrNull(it - 1))) }
        )
        OptionButtons(
            title = "Стан:",
            options = listOf("Усі") + PlantStatus.entries.map { it.title },
            selectedIndex = filter.status?.let { it.ordinal + 1 } ?: 0,
            onSelect = { onFilterChange(filter.copy(status = PlantStatus.entries.getOrNull(it - 1))) }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            InputField(
                value = filter.minPower,
                onValueChange = { onFilterChange(filter.copy(minPower = it)) },
                label = "Потужність від",
                modifier = Modifier.weight(1f),
                error = checkPower(filter.minPower)
            )
            InputField(
                value = filter.maxPower,
                onValueChange = { onFilterChange(filter.copy(maxPower = it)) },
                label = "Потужність до",
                modifier = Modifier.weight(1f),
                error = checkPower(filter.maxPower)
            )
        }

        OptionButtons(
            title = "Сортування:",
            options = SortType.entries.map { it.title },
            selectedIndex = filter.sortType.ordinal,
            onSelect = { onFilterChange(filter.copy(sortType = SortType.entries[it])) }
        )

        Row {
            TextButton(onClick = { onFilterChange(filter.copy(ascending = !filter.ascending)) }) {
                Text(if (filter.ascending) "За зростанням ↑" else "За спаданням ↓")
            }
            TextButton(onClick = onReset) {
                Text("Скинути фільтри")
            }
        }
    }
}
