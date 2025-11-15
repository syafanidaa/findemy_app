package com.example.findemy.data.remote.jadwal

import com.example.findemy.data.model.JadwalRequest
import com.example.findemy.data.model.JadwalListResponse
import com.example.findemy.data.model.JadwalSingleResponse
import com.example.findemy.data.model.MessageResponse
import retrofit2.Response
import retrofit2.http.*

interface JadwalService {
    @GET("jadwal")
    suspend fun getJadwals(
        @Query("hari") hari: String? = null
    ): Response<JadwalListResponse>

    @GET("jadwal/{id}")
    suspend fun getJadwal(
        @Path("id") id: Int
    ): Response<JadwalSingleResponse>

    @POST("jadwal")
    suspend fun createJadwal(
        @Body request: JadwalRequest
    ): Response<JadwalSingleResponse>

    @PUT("jadwal/{id}")
    suspend fun updateJadwal(
        @Path("id") id: Int,
        @Body request: JadwalRequest
    ): Response<JadwalSingleResponse>

    @DELETE("jadwal/{id}")
    suspend fun deleteJadwal(
        @Path("id") id: Int
    ): Response<MessageResponse>
}