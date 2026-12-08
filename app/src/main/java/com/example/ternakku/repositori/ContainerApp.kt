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

class DefaultContainerApp : ContainerApp {
    // 10.0.2.2 = alamat "localhost" laptop jika dilihat dari emulator
    private val baseUrl = "http://10.0.2.2:3000/api/v1/"

    // Menampilkan isi request & response di Logcat (membantu debugging)
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // Menempelkan header "Authorization: Bearer <token>" ke setiap request
    // jika user sudah login
    private val tokenInterceptor = Interceptor { chain ->
        val requestAsli = chain.request()
        val token = SesiLogin.token
        val request = if (token != null) {
            requestAsli.newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            requestAsli
        }
        chain.proceed(request)
    }

    private val klien = OkHttpClient.Builder()
        .addInterceptor(tokenInterceptor)
        .addInterceptor(logging)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(
            Json {
                ignoreUnknownKeys = true   // abaikan field lain dari backend (createdAt, updatedAt)
                isLenient = true
            }.asConverterFactory("application/json".toMediaType())
        )
        .client(klien)
        .build()

    private val retrofitService: ServiceApiTernak by lazy {
        retrofit.create(ServiceApiTernak::class.java)
    }

    override val repositoryTernak: RepositoryTernak by lazy {
        JaringanRepositoryTernak(retrofitService)
    }
}

class AplikasiTernak : Application() {
    lateinit var container: ContainerApp
    override fun onCreate() {
        super.onCreate()
        this.container = DefaultContainerApp()
    }
}