package com.example.ternakku.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Bentuk data hewan dari backend (tabel "hewans")
@Serializable
data class DataHewan(
    val id: Int,
    val nama: String,
    val jenis: String,
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    val harga: Int,
    val status: String
)

// Data yang dikirim ke backend saat tambah / edit hewan (tanpa id)
@Serializable
data class HewanRequest(
    val nama: String,
    val jenis: String,
    @SerialName("tanggal_lahir") val tanggalLahir: String,
    val harga: Int,
    val status: String
)

// Response GET semua hewan
@Serializable
data class ResponseListHewan(
    val success: Boolean,
    val message: String,
    val data: List<DataHewan>
)

// Response GET satu / POST / PUT hewan
@Serializable
data class ResponseHewan(
    val success: Boolean,
    val message: String,
    val data: DataHewan? = null
)

// Response DELETE
@Serializable
data class ResponsePesan(
    val success: Boolean? = null,
    val message: String? = null
)

