package com.example.findemy.data.model

data class JadwalRequest(
    val mata_kuliah: String,
    val dosen: String,
    val ruangan: String,
    val hari: String,
    val jam_mulai: String,
    val jam_selesai: String,
    val pasang_pengingat: Boolean,
)