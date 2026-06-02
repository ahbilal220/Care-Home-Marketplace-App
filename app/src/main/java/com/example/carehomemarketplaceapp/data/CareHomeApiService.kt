package com.example.carehomemarketplaceapp.data

import retrofit2.http.*

interface CareHomeApiService {

    // --- PUBLIC USER ENDPOINTS ---
    @GET("api/public/carehomes")
    suspend fun getApprovedCareHomes(): List<CareHomeResponse>

    @POST("api/public/shortlist/{care_home_id}")
    suspend fun addToShortlist(@Path("care_home_id") careHomeId: Int): Map<String, Any>

    @GET("api/public/shortlist")
    suspend fun getUserShortlist(): List<CareHomeResponse>

    @POST("api/public/enquiries")
    suspend fun sendEnquiry(@Body enquiry: EnquiryCreate): EnquiryResponse


    // --- PROVIDER ENDPOINTS ---
    @POST("api/provider/carehomes")
    suspend fun registerCareHome(@Body homeData: CareHomeCreate): CareHomeResponse

    @PATCH("api/provider/carehomes/{home_id}/availability")
    suspend fun updateAvailability(
        @Path("home_id") homeId: Int,
        @Query("available_rooms") availableRooms: Int,
        @Query("is_available") isAvailable: Boolean
    ): Map<String, Any>

    @GET("api/provider/enquiries")
    suspend fun getProviderEnquiries(): List<EnquiryResponse>

    @PATCH("api/provider/enquiries/{enquiry_id}/respond")
    suspend fun respondToEnquiry(
        @Path("enquiry_id") enquiryId: Int,
        @Body payload: ProviderResponseUpdate
    ): EnquiryResponse


    // --- ADMIN ENDPOINTS ---
    @GET("api/admin/carehomes/pending")
    suspend fun getPendingRegistrations(): List<CareHomeResponse>

    @PATCH("api/admin/carehomes/{home_id}/review")
    suspend fun reviewRegistration(
        @Path("home_id") homeId: Int,
        @Body review: AdminReview
    ): Map<String, Any>
}