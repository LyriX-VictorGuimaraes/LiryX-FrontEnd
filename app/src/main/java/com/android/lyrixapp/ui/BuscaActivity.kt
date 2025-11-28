package com.android.lyrixapp.ui

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.lyrixapp.R
import com.android.lyrixapp.api.SpotifyApi
import com.android.lyrixapp.model.SpotifySearchResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class BuscaActivity : AppCompatActivity() {

    private lateinit var token: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_busca)

        token = intent.getStringExtra("TOKEN") ?: ""

        val etBusca = findViewById<EditText>(R.id.etBusca)
        val btnPesquisar = findViewById<Button>(R.id.btnPesquisar)

        btnPesquisar.setOnClickListener {
            val termo = etBusca.text.toString()
            if (termo.isNotEmpty()) {
                pesquisarNoSpotify(termo)
            }
        }
    }

    private fun pesquisarNoSpotify(termo: String) {
        val authHeader = "Bearer $token"

        SpotifyApi.service.buscarMusicas(authHeader, termo).enqueue(object : Callback<SpotifySearchResponse> {
            override fun onResponse(call: Call<SpotifySearchResponse>, response: Response<SpotifySearchResponse>) {
                if (response.isSuccessful) {
                    val musicas = response.body()?.tracks?.items

                    musicas?.forEach { musica ->
                        Log.d("Spotify", "Achei: ${musica.name} - ${musica.artists[0].name}")
                    }
                    Toast.makeText(applicationContext, "Achei ${musicas?.size} músicas!", Toast.LENGTH_SHORT).show()
                } else {
                    Log.e("Spotify", "Erro: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<SpotifySearchResponse>, t: Throwable) {
                Log.e("Spotify", "Falha: ${t.message}")
            }
        })
    }
}