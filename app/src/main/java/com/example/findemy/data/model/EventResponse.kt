package com.example.findemy.data.model

data class EventListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Event>
)

data class EventSingleResponse(
    val success: Boolean,
    val message: String,
    val data: Event
)

data class Event(
    val id: Int,
    val user_id: Int,
    val judul: String,
    val tanggal_mulai: String,
    val tanggal_selesai: String,
    val pasang_pengingat: Boolean,
    val created_at: String,
    val updated_at: String
)