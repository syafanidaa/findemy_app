package com.example.findemy.data.model

data class TransaksiListResponse(
    val success: Boolean,
    val message: String,
    val data: RekapTransaksi
)

data class TransaksiSingleResponse(
    val success: Boolean,
    val message: String,
    val data: Transaksi
)

data class RekapTransaksi(
    val bulan: String,
    val tahun: String,
    val saldo: String,
    val pemasukan: String,
    val pengeluaran: String,
    val selisih: String,
    val transaksi: List<Transaksi>
)

data class Transaksi(
    val id: Int,
    val user_id: Int,
    val rekening_id: Int,
    val jenis: String,
    val keterangan: String,
    val jumlah: Int,
    val rekening: Rekening,
    val created_at: String,
    val updated_at: String
)