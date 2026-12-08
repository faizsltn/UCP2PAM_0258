package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.repositori.RepositoryTernak
import com.example.ternakku.repositori.SesiLogin
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface StatusUiHewan {
    data class Success(val hewan: List<DataHewan> = listOf()) : StatusUiHewan
    object Error : StatusUiHewan
    object Loading : StatusUiHewan
    object SesiHabis : StatusUiHewan   // token tidak valid / kadaluarsa (401 / 403)
}

class HomeViewModel(private val repositoryTernak: RepositoryTernak) : ViewModel() {
    // Berisi SEMUA hewan dari backend
    var listHewan: StatusUiHewan by mutableStateOf(StatusUiHewan.Loading)
        private set

    // Teks di kolom pencarian
    var kataKunci by mutableStateOf("")
        private set

    val username: String
        get() = SesiLogin.username ?: ""

    /* Hewan yang ditampilkan di katalog:
       semua hewan, atau hanya yang nama/jenisnya cocok dengan kata kunci.
       Pencarian dilakukan di aplikasi, backend tidak perlu diubah */
    val hewanTampil: List<DataHewan>
        get() {
            val semua = (listHewan as? StatusUiHewan.Success)?.hewan ?: return emptyList()
            val kata = kataKunci.trim()
            if (kata.isBlank()) return semua
            return semua.filter {
                it.nama.contains(kata, ignoreCase = true) ||
                        it.jenis.contains(kata, ignoreCase = true)
            }
        }

    init {
        loadHewan()
    }

    fun updateKataKunci(kata: String) {
        kataKunci = kata
    }

    fun loadHewan() {
        viewModelScope.launch {
            // Tampilkan loading hanya jika belum ada data, supaya daftar tidak berkedip
            if (listHewan !is StatusUiHewan.Success) listHewan = StatusUiHewan.Loading
            listHewan = try {
                StatusUiHewan.Success(repositoryTernak.getDataHewan())
            } catch (e: HttpException) {
                if (e.code() == 401 || e.code() == 403) StatusUiHewan.SesiHabis
                else StatusUiHewan.Error
            } catch (e: IOException) {
                StatusUiHewan.Error
            } catch (e: Exception) {
                StatusUiHewan.Error
            }
        }
    }

    fun logout() {
        SesiLogin.hapus()
    }
}