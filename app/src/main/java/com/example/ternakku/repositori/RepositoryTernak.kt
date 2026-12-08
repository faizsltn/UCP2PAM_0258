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

class JaringanRepositoryTernak(
    private val serviceApiTernak: ServiceApiTernak
) : RepositoryTernak {

    override suspend fun login(request: LoginRequest): Response<LoginResponse> =
        serviceApiTernak.login(request)

    override suspend fun register(request: RegisterRequest): Response<RegisterResponse> =
        serviceApiTernak.register(request)

    // Backend membungkus data dalam { success, message, data },
    // jadi di sini kita ambil bagian "data"-nya saja
    override suspend fun getDataHewan(): List<DataHewan> =
        serviceApiTernak.getHewan().data

    override suspend fun getSatuHewan(id: Int): DataHewan =
        checkNotNull(serviceApiTernak.getSatuHewan(id).data)

    override suspend fun postDataHewan(hewan: HewanRequest): Response<ResponseHewan> =
        serviceApiTernak.postHewan(hewan)

    override suspend fun editSatuHewan(id: Int, hewan: HewanRequest): Response<ResponseHewan> =
        serviceApiTernak.editSatuHewan(id, hewan)

    override suspend fun hapusSatuHewan(id: Int): Response<ResponsePesan> =
        serviceApiTernak.hapusSatuHewan(id)
}