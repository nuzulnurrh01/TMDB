package com.example.tmdbfilm.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdbfilm.data.model.Movie
import com.example.tmdbfilm.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * State untuk merepresentasikan kondisi UI (Loading, Success, Error).
 */
sealed class MovieUiState {
    object Loading : MovieUiState()
    data class Success(val movies: List<Movie>) : MovieUiState()
    data class Error(val message: String) : MovieUiState()
}

/**
 * ViewModel untuk mengelola logika bisnis dan menyediakan data untuk UI.
 * Menggunakan StateFlow untuk mengirimkan perubahan state ke View.
 */
class MovieViewModel(private val repository: MovieRepository) : ViewModel() {

    // Internal mutable state
    private val _uiState = MutableStateFlow<MovieUiState>(MovieUiState.Loading)
    
    // External immutable state yang diobservasi oleh Compose
    val uiState: StateFlow<MovieUiState> = _uiState.asStateFlow()

    init {
        fetchMovies()
    }

    /**
     * Mengambil data film dari repository secara asinkronus.
     */
    fun fetchMovies() {
        viewModelScope.launch {
            _uiState.value = MovieUiState.Loading
            try {
                val movies = repository.getPopularMovies()
                if (movies.isNotEmpty()) {
                    _uiState.value = MovieUiState.Success(movies)
                } else {
                    _uiState.value = MovieUiState.Error("Gagal memuat film atau daftar kosong.")
                }
            } catch (e: Exception) {
                _uiState.value = MovieUiState.Error("Terjadi kesalahan: ${e.message}")
            }
        }
    }

    /**
     * Mendapatkan data film berdasarkan ID dari state yang sudah ada.
     */
    fun getMovieById(movieId: Int): Movie? {
        return (uiState.value as? MovieUiState.Success)?.movies?.find { it.id == movieId }
    }
}
