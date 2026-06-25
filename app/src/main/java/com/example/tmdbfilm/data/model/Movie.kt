package com.example.tmdbfilm.data.model

import com.google.gson.annotations.SerializedName

/**
 * Model data untuk merepresentasikan satu item film dari TMDB API.
 */
data class Movie(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String,
    @SerializedName("overview") val overview: String,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("release_date") val releaseDate: String?,
    @SerializedName("vote_average") val voteAverage: Double
) {
    // Helper untuk mendapatkan URL gambar poster lengkap
    val fullPosterUrl: String
        get() = "https://image.tmdb.org/t/p/w500$posterPath"
}

/**
 * Model data untuk membungkus response list film dari API.
 */
data class MovieResponse(
    @SerializedName("results") val results: List<Movie>
)
