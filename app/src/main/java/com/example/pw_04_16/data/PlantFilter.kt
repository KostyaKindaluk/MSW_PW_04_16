package com.example.pw_04_16.data

enum class SortType(val title: String) {
    NAME("Назва"),
    TYPE("Тип"),
    STATUS("Стан"),
    POWER("Потужність")
}

data class PlantFilter(
    val type: PlantType? = null,
    val status: PlantStatus? = null,
    val minPower: String = "",
    val maxPower: String = "",
    val sortType: SortType = SortType.NAME,
    val ascending: Boolean = true
)

fun checkPower(text: String): String? {
    if (text.isBlank()) {
        return null
    }
    val value = toNumber(text)
    if (value == null || value.isNaN() || value < 0) {
        return "Введіть додатне число"
    }
    return null
}

fun toNumber(text: String): Double? {
    return text.trim().replace(',', '.').toDoubleOrNull()
}

fun filterAndSort(plants: List<BiogasPlant>, filter: PlantFilter): List<BiogasPlant> {
    val minPower = toNumber(filter.minPower) ?: 0.0
    val maxPower = toNumber(filter.maxPower) ?: Double.MAX_VALUE

    val filtered = plants
        .filter { filter.type == null || it.type == filter.type }
        .filter { filter.status == null || it.status == filter.status }
        .filter { it.power in minPower..maxPower }

    val sorted = when (filter.sortType) {
        SortType.NAME -> filtered.sortedBy { it.name }
        SortType.TYPE -> filtered.sortedBy { it.type.title }
        SortType.STATUS -> filtered.sortedBy { it.status.title }
        SortType.POWER -> filtered.sortedBy { it.power }
    }

    return if (filter.ascending) sorted else sorted.reversed()
}
