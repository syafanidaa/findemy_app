package com.example.findemy.data.model

data class TugasListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Tugas>
)

data class TugasSingleResponse(
    val success: Boolean,
    val message: String,
    val data: Tugas
)

data class Tugas(
    val id: Int,
    val user_id: Int,
    val jadwal: Jadwal,
    val judul: String,
    val deskripsi: String,
    val deadline: String,
    val status: String,
    val pasang_pengingat: Boolean,
    val created_at: String,
    val updated_at: String
)