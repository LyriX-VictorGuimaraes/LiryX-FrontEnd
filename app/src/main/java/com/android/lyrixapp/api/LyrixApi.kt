package com.android.lyrixapp.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object LyrixApi {
    private const val BASE_URL = "http://10.0.2.2:8080/"

    val service: LyrixService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LyrixService::class.java)
    }
}