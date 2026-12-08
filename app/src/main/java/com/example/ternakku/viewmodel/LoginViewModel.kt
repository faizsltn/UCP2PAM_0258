package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ternakku.modeldata.LoginRequest
import com.example.ternakku.repositori.RepositoryTernak
import com.example.ternakku.repositori.SesiLogin
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.IOException

data class UIStateLogin(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val pesanError: String? = null
)

class LoginViewModel(private val repositoryTernak: RepositoryTernak) : ViewModel() {
    var uiStateLogin by mutableStateOf(UIStateLogin())
        private set

    fun updateEmail(email: String) {
        uiStateLogin = uiStateLogin.copy(email = email, pesanError = null)
    }

    fun updatePassword(password: String) {
        uiStateLogin = uiStateLogin.copy(password = password, pesanError = null)
    }

    fun isInputValid(): Boolean = with(uiStateLogin) {
        email.isNotBlank() && password.isNotBlank()
    }

    /* Mengirim email & password ke backend.
       Jika berhasil, token JWT disimpan di SesiLogin */
    suspend fun login(): Boolean {
        if (!isInputValid()) return false
        uiStateLogin = uiStateLogin.copy(isLoading = true, pesanError = null)
        return try {
            val resp = repositoryTernak.login(
                LoginRequest(uiStateLogin.email.trim(), uiStateLogin.password)
            )
            val body = resp.body()
            if (resp.isSuccessful && body != null) {
                SesiLogin.simpan(body.token, body.user.username)
                uiStateLogin = uiStateLogin.copy(isLoading = false)
                true
            } else {
                uiStateLogin = uiStateLogin.copy(
                    isLoading = false,
                    pesanError = ambilPesanError(resp.errorBody()?.string(), "Login gagal")
                )
                false
            }
        } catch (e: IOException) {
            uiStateLogin = uiStateLogin.copy(
                isLoading = false,
                pesanError = "Tidak dapat terhubung ke server"
            )
            false
        }
    }
}

/* Membaca pesan error dari backend.
   Backend mengirim { "message": "..." } atau { "errors": [ { "msg": "..." } ] } */
fun ambilPesanError(errorBody: String?, pesanDefault: String): String {
    if (errorBody.isNullOrBlank()) return pesanDefault
    return try {
        val json = Json.parseToJsonElement(errorBody).jsonObject
        json["errors"]?.jsonArray?.firstOrNull()?.jsonObject?.get("msg")?.jsonPrimitive?.contentOrNull
            ?: json["message"]?.jsonPrimitive?.contentOrNull
            ?: pesanDefault
    } catch (e: Exception) {
        pesanDefault
    }
}