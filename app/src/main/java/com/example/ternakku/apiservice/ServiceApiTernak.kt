package com.example.ternakku.apiservice

import com.example.ternakku.modeldata.HewanRequest
import com.example.ternakku.modeldata.LoginRequest
import com.example.ternakku.modeldata.LoginResponse
import com.example.ternakku.modeldata.RegisterRequest
import com.example.ternakku.modeldata.RegisterResponse
import com.example.ternakku.modeldata.ResponseHewan
import com.example.ternakku.modeldata.ResponseListHewan
import com.example.ternakku.modeldata.ResponsePesan
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ServiceApiTernak {

    // ===== Auth (tidak perlu token) =====
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    // ===== Hewan (wajib token, ditempel otomatis oleh interceptor) =====
    @GET("hewan")
    suspend fun getHewan(): ResponseListHewan

    @GET("hewan/{id}")
    suspend fun getSatuHewan(@Path("id") id: Int): ResponseHewan

    @POST("hewan")
    suspend fun postHewan(@Body hewan: HewanRequest): Response<ResponseHewan>

    @PUT("hewan/{id}")
    suspend fun editSatuHewan(@Path("id") id: Int, @Body hewan: HewanRequest): Response<ResponseHewan>

    @DELETE("hewan/{id}")
    suspend fun hapusSatuHewan(@Path("id") id: Int): Response<ResponsePesan>
}