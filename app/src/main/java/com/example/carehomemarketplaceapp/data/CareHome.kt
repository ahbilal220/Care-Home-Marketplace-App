package com.example.carehomemarketplaceapp.data


data class CareHome(
    val id: String,
    val name: String,
    val group: String = "",
    val location: String,
    val description: String = "",
    val availableRooms: Int = 0,
    val totalRooms: Int = 0,
    val pricePerWeek: Int = 0,
    val careType: String,
    val submissionDate: String = ""
)