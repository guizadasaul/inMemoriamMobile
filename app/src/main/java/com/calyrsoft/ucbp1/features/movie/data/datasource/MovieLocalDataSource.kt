package com.calyrsoft.ucbp1.features.movie.data.datasource


import com.calyrsoft.ucbp1.features.movie.data.database.dao.IMovieDao
import com.calyrsoft.ucbp1.features.movie.data.database.entity.MovieEntity

class MovieLocalDataSource ( val dao: IMovieDao
    ) {
        suspend fun rate(movieId: Int, rate: Int) {
            // Recuperar entidad existente y actualizar rate sin perder isFavorite
            val existing = dao.getMovieById(movieId)
            val entity = existing?.copy(rate = rate) ?: MovieEntity(id = movieId, rate = rate)
            dao.insert(entity)
        }

        suspend fun getRatingForMovie(movieId: Int): Int {
            return dao.getRatingForMovie(movieId) ?: 0
        }

        suspend fun getMovieById(movieId: Int): MovieEntity? {
            return dao.getMovieById(movieId)
        }

        suspend fun markFavorite(movieId: Int, favorite: Boolean) {
            val now = if (favorite) System.currentTimeMillis() else null
            // Try to update existing row, if not exists insert a minimal one
            val existing = dao.getMovieById(movieId)
            if (existing != null) {
                dao.updateFavorite(movieId, favorite, now)
            } else {
                dao.insert(MovieEntity(id = movieId, rate = existing?.rate ?: 0, isFavorite = favorite, favoritedAt = now))
            }
        }

        suspend fun getFavorites(): List<MovieEntity> {
            return dao.getFavorites()
        }
    }