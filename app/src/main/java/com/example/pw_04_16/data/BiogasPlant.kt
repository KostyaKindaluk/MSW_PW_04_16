package com.example.pw_04_16.data

enum class PlantType(val title: String) {
    AGRARIAN("Аграрна"),
    MUNICIPAL("Комунальна"),
    INDUSTRIAL("Промислова")
}

enum class PlantStatus(val title: String) {
    WORKING("Працює"),
    REPAIR("Ремонт"),
    STOPPED("Зупинена")
}

data class BiogasPlant(
    val id: Int,
    val name: String,
    val type: PlantType,
    val status: PlantStatus,
    val description: String,
    val power: Double,
    val latitude: Double,
    val longitude: Double
)

fun getBiogasPlants(): List<BiogasPlant> {
    return listOf(
        BiogasPlant(
            1, "Установка Київ", PlantType.MUNICIPAL, PlantStatus.WORKING,
            "Переробляє осад міських очисних споруд", 2400.0, 50.4501, 30.5234
        ),
        BiogasPlant(
            2, "Установка Полтава", PlantType.AGRARIAN, PlantStatus.WORKING,
            "Працює на відходах тваринницького комплексу", 1800.0, 49.5883, 34.5514
        ),
        BiogasPlant(
            3, "Установка Вінниця", PlantType.AGRARIAN, PlantStatus.REPAIR,
            "Використовує курячий послід і силос кукурудзи", 3200.0, 49.2331, 28.4682
        ),
        BiogasPlant(
            4, "Установка Львів", PlantType.MUNICIPAL, PlantStatus.WORKING,
            "Збирає біогаз із міського сміттєзвалища", 1100.0, 49.8397, 24.0297
        ),
        BiogasPlant(
            5, "Установка Дніпро", PlantType.INDUSTRIAL, PlantStatus.STOPPED,
            "Переробляє відходи харчового підприємства", 1500.0, 48.4647, 35.0462
        ),
        BiogasPlant(
            6, "Установка Черкаси", PlantType.INDUSTRIAL, PlantStatus.WORKING,
            "Працює на жомі цукрового заводу", 2700.0, 49.4444, 32.0598
        ),
        BiogasPlant(
            7, "Установка Житомир", PlantType.AGRARIAN, PlantStatus.WORKING,
            "Працює на гної та рослинних рештках", 950.0, 50.2547, 28.6587
        ),
        BiogasPlant(
            8, "Установка Одеса", PlantType.MUNICIPAL, PlantStatus.REPAIR,
            "Збирає біогаз із полігону твердих відходів", 2100.0, 46.4825, 30.7233
        )
    )
}
