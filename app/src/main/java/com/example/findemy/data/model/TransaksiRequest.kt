package com.example.findemy.data.model

data class TransaksiRequest(
    val rekening_id: Int,
    val jenis: String,
    val keterangan: String,
    val jumlah: Int,
)