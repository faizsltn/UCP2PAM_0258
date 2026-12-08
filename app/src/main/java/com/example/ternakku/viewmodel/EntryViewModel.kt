package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.modeldata.HewanRequest
import com.example.ternakku.repositori.RepositoryTernak
import java.io.IOException
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale

class EntryViewModel(private val repositoryTernak: RepositoryTernak) : ViewModel() {
    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    fun updateUiState(detailHewan: DetailHewan) {
        uiStateHewan = UIStateHewan(
            detailHewan = detailHewan,
            isEntryValid = detailHewan.isValid()
        )
        pesanError = null
    }

    /* Menyimpan data hewan baru.
       Mengembalikan id hewan baru jika berhasil (dipakai untuk menyimpan foto),
       atau null jika gagal */
    suspend fun addHewan(): Int? {
        if (!uiStateHewan.detailHewan.isValid()) return null
        return try {
            val resp = repositoryTernak.postDataHewan(uiStateHewan.detailHewan.toHewanRequest())
            val idBaru = resp.body()?.data?.id
            if (resp.isSuccessful && idBaru != null) {
                idBaru
            } else {
                pesanError = ambilPesanError(resp.errorBody()?.string(), "Gagal menambah data")
                null
            }
        } catch (e: IOException) {
            pesanError = "Tidak dapat terhubung ke server"
            null
        }
    }
}

data class UIStateHewan(
    val detailHewan: DetailHewan = DetailHewan(),
    val isEntryValid: Boolean = false
)

/* Data yang tampil di form (semua String supaya mudah dipakai di TextField) */
data class DetailHewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = "tersedia"
)

/* Validasi input form, dipakai di Entry dan Edit */
fun DetailHewan.isValid(): Boolean =
    nama.isNotBlank() &&
            jenis.isNotBlank() &&
            tanggalLahirValid(tanggalLahir) &&
            (harga.toIntOrNull() ?: 0) > 0

/* Cek format tanggal YYYY-MM-DD dan tanggalnya benar-benar ada */
fun tanggalLahirValid(tanggal: String): Boolean {
    if (!Regex("""\d{4}-\d{2}-\d{2}""").matches(tanggal)) return false
    return try {
        SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { isLenient = false }.parse(tanggal)
        true
    } catch (e: ParseException) {
        false
    }
}

fun DetailHewan.toHewanRequest(): HewanRequest = HewanRequest(
    nama = nama.trim(),
    jenis = jenis.trim(),
    tanggalLahir = tanggalLahir.trim(),
    harga = harga.toInt(),
    status = status
)

fun DataHewan.toUiStateHewan(isEntryValid: Boolean = false): UIStateHewan = UIStateHewan(
    detailHewan = this.toDetailHewan(),
    isEntryValid = isEntryValid
)

fun DataHewan.toDetailHewan(): DetailHewan = DetailHewan(
    id = id,
    nama = nama,
    jenis = jenis,
    tanggalLahir = tanggalLahir ?: "",
    harga = harga.toString(),
    status = status
)