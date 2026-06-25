package com.example.tmdbfilm.data.repository

import com.example.tmdbfilm.data.model.Movie
import com.example.tmdbfilm.data.network.TmdbApiService

/**
 * Repository bertugas sebagai abstraksi sumber data.
 * Memisahkan logika pengambilan data dari ViewModel.
 */
class MovieRepository(private val apiService: TmdbApiService) {

    // Ganti dengan API Key TMDB Anda sendiri
    private val apiKey = "cb1a0b56a5c35c730ea4697450292a19"

    /**
     * Mengambil daftar film populer dari API.
     */
    suspend fun getPopularMovies(): List<Movie> {
        return try {
            val response = apiService.getPopularMovies(apiKey)
            response.results
        } catch (e: Exception) {
            emptyList()
        }
    }
}
