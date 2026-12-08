package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.repositori.RepositoryTernak
import com.example.ternakku.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch
import java.io.IOException

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryTernak: RepositoryTernak
) : ViewModel() {

    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    private val idHewan: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    /* Saat halaman Edit dibuka, data lama langsung dimuat ke form */
    init {
        viewModelScope.launch {
            try {
                val hewan = repositoryTernak.getSatuHewan(idHewan)
                uiStateHewan = hewan.toUiStateHewan(isEntryValid = hewan.toDetailHewan().isValid())
            } catch (e: Exception) {
                pesanError = "Gagal memuat data hewan"
            }
        }
    }

    fun updateUiState(detailHewan: DetailHewan) {
        uiStateHewan = UIStateHewan(
            detailHewan = detailHewan,
            isEntryValid = detailHewan.isValid()
        )
        pesanError = null
    }
