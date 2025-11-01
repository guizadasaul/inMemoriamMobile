package com.calyrsoft.ucbp1.features.movie.domain.usecase

import com.calyrsoft.ucbp1.features.movie.domain.repository.IMoviesRepository

class ToggleFavoriteUseCase(private val movieRepository: IMoviesRepository) {
    suspend fun invoke(movieId: Int, favorite: Boolean): Result<Unit> {
        return movieRepository.toggleFavorite(movieId, favorite)
    }
}

