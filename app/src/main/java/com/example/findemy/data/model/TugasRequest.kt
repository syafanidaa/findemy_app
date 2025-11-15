package com.example.findemy.data.model

data class TugasRequest(
    val jadwal_id: Int,
    val judul: String,
    val deskripsi: String,
    val deadline: String,
    val status: String,
    val pasang_pengingat: Boolean,
)