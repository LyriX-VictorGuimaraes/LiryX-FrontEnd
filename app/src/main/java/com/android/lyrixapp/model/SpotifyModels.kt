package com.android.lyrixapp.model

import com.google.gson.annotations.SerializedName

data class SpotifySearchResponse(
    val tracks: Tracks
)

data class Tracks(
    val items: List<SpotifyTrack>
)

data class SpotifyTrack(
    val id: String,
    val name: String,
    val artists: List<SpotifyArtist>,
    val album: SpotifyAlbum
)

data class SpotifyArtist(
    val name: String
)

data class SpotifyAlbum(
    @SerializedName("images") val images: List<SpotifyImage>
)

data class SpotifyImage(
    val url: String
)