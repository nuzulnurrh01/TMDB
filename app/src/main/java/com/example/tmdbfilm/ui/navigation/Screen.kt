package com.example.tmdbfilm.ui.navigation

/**
 * Representasi rute navigasi di dalam aplikasi.
 */
sealed class Screen(val route: String) {
    object MovieList : Screen("movie_list")
    object MovieDetail : Screen("movie_detail/{movieId}") {
        fun createRoute(movieId: Int) = "movie_detail/$movieId"
    }
}
