package com.example.tmdbfilm.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tmdbfilm.data.network.TmdbApiService
import com.example.tmdbfilm.data.repository.MovieRepository
import com.example.tmdbfilm.ui.screen.MovieDetailScreen
import com.example.tmdbfilm.ui.screen.MovieListScreen
import com.example.tmdbfilm.ui.viewmodel.MovieViewModel
import com.example.tmdbfilm.ui.viewmodel.MovieViewModelFactory

/**
 * Komponen utama Navigasi untuk mengatur perpindahan antar layar.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    // Inisialisasi dependensi secara manual (Sederhana)
    val apiService = TmdbApiService.create()
    val repository = MovieRepository(apiService)
    val viewModel: MovieViewModel = viewModel(factory = MovieViewModelFactory(repository))

    NavHost(
        navController = navController,
        startDestination = Screen.MovieList.route
    ) {
        // Layar Daftar Film
        composable(Screen.MovieList.route) {
            MovieListScreen(
                viewModel = viewModel,
                onMovieClick = { movie ->
                    navController.navigate(Screen.MovieDetail.createRoute(movie.id))
                }
            )
        }
        
        // Layar Detail Film dengan argumen movieId
        composable(
            route = Screen.MovieDetail.route,
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0
            MovieDetailScreen(
                movieId = movieId,
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
