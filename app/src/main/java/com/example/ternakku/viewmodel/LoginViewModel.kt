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
