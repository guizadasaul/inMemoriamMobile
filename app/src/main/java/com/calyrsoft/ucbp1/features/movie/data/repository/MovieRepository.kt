package com.calyrsoft.ucbp1.features.movie.data.repository

import com.calyrsoft.ucbp1.features.movie.data.datasource.MovieLocalDataSource
import com.calyrsoft.ucbp1.features.movie.data.datasource.MovieRemoteDataSource
import com.calyrsoft.ucbp1.features.movie.data.merge
import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel
import com.calyrsoft.ucbp1.features.movie.domain.repository.IMoviesRepository

class MovieRepository(
    private val movieRemoteDataSource: MovieRemoteDataSource,
    private val movieLocalDataSource: MovieLocalDataSource
): IMoviesRepository {
    override suspend fun fetchPopularMovies(): Result<List<MovieModel>> {
       return try {
          val remoteMoviesResult = movieRemoteDataSource.fetchPopularMovies()
          remoteMoviesResult.fold(
              onSuccess = { movies ->
                  // Merge con información local por id
                  val enriched = movies.map { movie ->
                      val localEntity = movieLocalDataSource.getMovieById(movie.id)
                      movie.merge(localEntity)
                  }
                      .sortedByDescending { it.rating }
                  Result.success(enriched)
              },
              onFailure = {
                Result.failure(it)
              }
          )


       } catch (e: Exception) {
           Result.failure(e)
       }
    }

    override suspend fun rateMovie(movieId: Int, rating: Int): Result<Unit> {
        movieLocalDataSource.rate(movieId, rating)
        return Result.success(Unit)

    }

    override suspend fun getFavorites(): Result<List<MovieModel>> {
        return try {
            val localFavorites = movieLocalDataSource.getFavorites()
            // obtener lista remota para enriquecer datos (title/path/overview)
            val remoteResult = movieRemoteDataSource.fetchPopularMovies()
            val remoteMap = remoteResult.getOrDefault(emptyList()).associateBy { it.id }

            val enriched = localFavorites.map { entity ->
                val remote = remoteMap[entity.id]
                if (remote != null) {
                    remote.merge(entity)
                } else {
                    // crear MovieModel mínimo si no existe en remoto
                    MovieModel(
                        id = entity.id,
                        pathUrl = com.calyrsoft.ucbp1.features.github.domain.model.UrlPath("") ,
                        title = entity.title ?: "",
                        overview = "",
                        rating = entity.rate,
                        isFavorite = entity.isFavorite,
                        favoritedAt = entity.favoritedAt
                    )
                }
            }.sortedByDescending { it.rating }

            Result.success(enriched)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun toggleFavorite(movieId: Int, favorite: Boolean): Result<Unit> {
        movieLocalDataSource.markFavorite(movieId, favorite)
        return Result.success(Unit)
    }

}