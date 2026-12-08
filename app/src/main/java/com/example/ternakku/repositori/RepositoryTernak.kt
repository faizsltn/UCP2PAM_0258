package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.modeldata.HewanRequest
import com.example.ternakku.modeldata.LoginRequest
import com.example.ternakku.modeldata.LoginResponse
import com.example.ternakku.modeldata.RegisterRequest
import com.example.ternakku.modeldata.RegisterResponse
import com.example.ternakku.modeldata.ResponseHewan
import com.example.ternakku.modeldata.ResponsePesan
import retrofit2.Response

interface RepositoryTernak {
    // Auth
    suspend fun login(request: LoginRequest): Response<LoginResponse>
    suspend fun register(request: RegisterRequest): Response<RegisterResponse>

    // Hewan
    suspend fun getDataHewan(): List<DataHewan>
    suspend fun getSatuHewan(id: Int): DataHewan
    suspend fun postDataHewan(hewan: HewanRequest): Response<ResponseHewan>
    suspend fun editSatuHewan(id: Int, hewan: HewanRequest): Response<ResponseHewan>
    suspend fun hapusSatuHewan(id: Int): Response<ResponsePesan>
}
