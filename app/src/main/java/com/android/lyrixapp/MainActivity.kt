package com.android.lyrixapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.lyrixapp.ui.BuscaActivity
import com.spotify.sdk.android.auth.AuthorizationClient
import com.spotify.sdk.android.auth.AuthorizationRequest
import com.spotify.sdk.android.auth.AuthorizationResponse

class MainActivity : AppCompatActivity() {

    private val CLIENT_ID = "bddf490bead546298518bb456a756b10"
    private val REDIRECT_URI = "lyrix://callback"
    private val REQUEST_CODE = 1337

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLogin = findViewById<Button>(R.id.btnLoginSpotify)


        btnLogin.setOnClickListener {
            fazerLoginSpotify()
        }
    }

    private fun fazerLoginSpotify() {
        val builder = AuthorizationRequest.Builder(
            CLIENT_ID,
            AuthorizationResponse.Type.TOKEN,
            REDIRECT_URI
        )

        builder.setScopes(arrayOf("user-read-private", "playlist-read-private"))
        val request = builder.build()

        AuthorizationClient.openLoginActivity(this, REQUEST_CODE, request)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, intent: Intent?) {
        super.onActivityResult(requestCode, resultCode, intent)

        if (requestCode == REQUEST_CODE) {
            val response = AuthorizationClient.getResponse(resultCode, intent)

            when (response.type) {
                AuthorizationResponse.Type.TOKEN -> {
                    val accessToken = response.accessToken

                    val intent = Intent(this, BuscaActivity::class.java)
                    intent.putExtra("TOKEN", accessToken)
                    startActivity(intent)
                    finish()
                }

                AuthorizationResponse.Type.ERROR -> {
                    Toast.makeText(this, "Erro: ${response.error}", Toast.LENGTH_LONG).show()
                }
                else -> {
                    Toast.makeText(this, "Login cancelado", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}