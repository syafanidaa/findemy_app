package com.example.findemy.data.model


data class EventRequest(
    val judul: String,
    val tanggal_mulai: String,
    val tanggal_selesai: String,
    val pasang_pengingat: Boolean,
)