package com.example.carehomemarketplaceapp.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CareHomeResponse(
    val id: Int,
    val name: String,
    val location: String,
    val description: String,
    @Json(name = "total_rooms") val totalRooms: Int,
    @Json(name = "available_rooms") val availableRooms: Int,
    @Json(name = "price_per_week") val pricePerWeek: Int,
    @Json(name = "care_type") val careType: String,
    @Json(name = "image_url") val imageUrl: String,
    @Json(name = "registration_status") val registrationStatus: String,
    @Json(name = "is_available") val isAvailable: Boolean
)

@JsonClass(generateAdapter = true)
data class EnquiryCreate(
    @Json(name = "care_home_id") val careHomeId: Int,
    val message: String
)

@JsonClass(generateAdapter = true)
data class EnquiryResponse(
    val id: Int,
    @Json(name = "care_home_id") val careHomeId: Int,
    val message: String,
    @Json(name = "provider_response") val providerResponse: String?,
    val status: String,
    @Json(name = "created_at") val createdAt: String
)

@JsonClass(generateAdapter = true)
data class CareHomeCreate(
    val name: String,
    val location: String,
    val description: String,
    @Json(name = "total_rooms") val totalRooms: Int,
    @Json(name = "price_per_week") val pricePerWeek: Int,
    @Json(name = "care_type") val careType: String,
    @Json(name = "image_url") val imageUrl: String
)

@JsonClass(generateAdapter = true)
data class ProviderResponseUpdate(
    @Json(name = "response_text") val responseText: String
)

@JsonClass(generateAdapter = true)
data class AdminReview(
    val status: String // "approved" or "rejected"
)