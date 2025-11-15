package com.example.findemy.data.model

data class JadwalListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Jadwal>
)

data class JadwalSingleResponse(
    val success: Boolean,
    val message: String,
    val data: Jadwal
)

data class Jadwal(
    val id: Int,
    val user_id: Int,
    val mata_kuliah: String,
    val dosen: String,
    val ruangan: String,
    val hari: String,
    val jam_mulai: String,
    val jam_selesai: String,
    val pasang_pengingat: Boolean,
    val created_at: String,
    val updated_at: String
)