package com.example.ternakku.repositori

import android.app.Application
import com.example.ternakku.apiservice.ServiceApiTernak
import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

interface ContainerApp {
    val repositoryTernak: RepositoryTernak
}
