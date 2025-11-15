package com.example.findemy.data.model

data class RekeningListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Rekening>
)

data class RekeningSingleResponse(
    val success: Boolean,
    val message: String,
    val data: Rekening
)

data class Rekening(
    val id: Int,
    val user_id: Int,
    val nama: String,
    val saldo: Int,
    val created_at: String,
    val updated_at: String
)