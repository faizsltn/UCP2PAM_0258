package com.example.ternakku.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ternakku.modeldata.RegisterRequest
import com.example.ternakku.repositori.RepositoryTernak
import java.io.IOException

data class UIStateRegister(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val pesanError: String? = null
)

class RegisterViewModel(private val repositoryTernak: RepositoryTernak) : ViewModel() {
    var uiStateRegister by mutableStateOf(UIStateRegister())
        private set

    fun updateUsername(username: String) {
        uiStateRegister = uiStateRegister.copy(username = username, pesanError = null)
    }

    fun updateEmail(email: String) {
        uiStateRegister = uiStateRegister.copy(email = email, pesanError = null)
    }

    fun updatePassword(password: String) {
        uiStateRegister = uiStateRegister.copy(password = password, pesanError = null)
    }

    fun isInputValid(): Boolean = with(uiStateRegister) {
        username.isNotBlank() && email.isNotBlank() && password.isNotBlank()
    }

    /* Validasi di sisi aplikasi, aturannya sama dengan validasi di backend */
    private fun validasi(): String? = with(uiStateRegister) {
        when {
            username.trim().length < 3 -> "Username minimal 3 karakter"
            username.trim().contains(" ") -> "Username tidak boleh mengandung spasi"
            !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Format email salah"
            password.length < 8 -> "Password minimal 8 karakter"
            else -> null
        }
    }

    suspend fun register(): Boolean {
        val error = validasi()
        if (error != null) {
            uiStateRegister = uiStateRegister.copy(pesanError = error)
            return false
        }
        uiStateRegister = uiStateRegister.copy(isLoading = true, pesanError = null)
        return try {
            val resp = repositoryTernak.register(
                RegisterRequest(
                    username = uiStateRegister.username.trim(),
                    email = uiStateRegister.email.trim(),
                    password = uiStateRegister.password
                )
            )
            if (resp.isSuccessful) {
                uiStateRegister = uiStateRegister.copy(isLoading = false)
                true
            } else {
                uiStateRegister = uiStateRegister.copy(
                    isLoading = false,
                    pesanError = ambilPesanError(resp.errorBody()?.string(), "Registrasi gagal")
                )
                false
            }
        } catch (e: IOException) {
            uiStateRegister = uiStateRegister.copy(
                isLoading = false,
                pesanError = "Tidak dapat terhubung ke server"
            )
            false
        }
    }
}