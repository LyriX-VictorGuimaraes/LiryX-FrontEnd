package com.android.lyrixapp.api

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface LyrixService {
    @POST("favoritos")
    fun favoritarMusica(@Body dados: Any): Call<Any>
}