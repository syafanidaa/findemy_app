package com.example.findemy.data.remote.rekening

import com.example.findemy.data.model.MessageResponse
import com.example.findemy.data.model.RekeningListResponse
import com.example.findemy.data.model.RekeningRequest
import com.example.findemy.data.model.RekeningSingleResponse
import retrofit2.Response
import retrofit2.http.*

interface RekeningService {

    @GET("rekening")
    suspend fun getRekenings(): Response<RekeningListResponse>

    @POST("rekening")
    suspend fun createRekening(
        @Body request: RekeningRequest
    ): Response<RekeningSingleResponse>

    @PUT("rekening/{id}")
    suspend fun updateRekening(
        @Path("id") id: Int,
        @Body request: RekeningRequest
    ): Response<RekeningSingleResponse>

    @DELETE("rekening/{id}")
    suspend fun deleteRekening(
        @Path("id") id: Int
    ): Response<MessageResponse>
}