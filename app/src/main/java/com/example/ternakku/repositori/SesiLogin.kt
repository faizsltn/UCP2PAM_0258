package com.example.ternakku.repositori

// Menyimpan token JWT selama aplikasi berjalan.
// Dibuat "object" supaya hanya ada satu di seluruh aplikasi.
object SesiLogin {
    var token: String? = null
        private set
    var username: String? = null
        private set

    fun simpan(token: String, username: String) {
        this.token = token
        this.username = username
    }

    fun hapus() {
        token = null
        username = null
    }
}