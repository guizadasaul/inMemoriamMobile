package com.calyrsoft.ucbp1.features.movie.domain.repository

import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel

interface IMoviesRepository {
    suspend fun fetchPopularMovies(): Result<List<MovieModel>>
    suspend fun rateMovie(movieId: Int, rating: Int): Result<Unit>

    // Obtener favoritos locales (enriquecidos con datos remotos)
    suspend fun getFavorites(): Result<List<MovieModel>>

    // Alternar favorito
    suspend fun toggleFavorite(movieId: Int, favorite: Boolean): Result<Unit>
}