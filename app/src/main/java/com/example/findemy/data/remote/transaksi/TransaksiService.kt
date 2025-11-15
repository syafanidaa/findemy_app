package com.example.findemy.data.remote.transaksi

import com.example.findemy.data.model.MessageResponse
import com.example.findemy.data.model.TransaksiListResponse
import com.example.findemy.data.model.TransaksiRequest
import com.example.findemy.data.model.TransaksiSingleResponse
import retrofit2.Response
import retrofit2.http.*

interface TransaksiService {
    @GET("transaksi")
    suspend fun getTransaksis(
        @Query("bulan") bulan: String? = null,
        @Query("tahun") tahun: String? = null
    ): Response<TransaksiListResponse>

    @POST("transaksi")
    suspend fun createTransaksi(
        @Body request: TransaksiRequest
    ): Response<TransaksiSingleResponse>

    @PUT("rekening/{id}")
    suspend fun updateTransaksi(
        @Path("id") id: Int,
        @Body request: TransaksiRequest
    ): Response<TransaksiSingleResponse>

    @DELETE("rekening/{id}")
    suspend fun deleteTransaksi(
        @Path("id") id: Int
    ): Response<MessageResponse>
}