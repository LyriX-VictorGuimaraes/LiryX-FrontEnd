package com.android.lyrixapp.api

import com.android.lyrixapp.model.SpotifySearchResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface SpotifyService {
    @GET("search")
    fun buscarMusicas(
        @Header("Authorization") token: String,
        @Query("q") query: String,
        @Query("type") type: String = "track",
        @Query("limit") limit: Int = 10
    ): Call<SpotifySearchResponse>
}