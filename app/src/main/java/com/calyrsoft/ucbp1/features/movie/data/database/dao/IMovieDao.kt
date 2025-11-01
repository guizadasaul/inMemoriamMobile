package com.calyrsoft.ucbp1.features.movie.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.calyrsoft.ucbp1.features.movie.data.database.entity.MovieEntity

@Dao
interface IMovieDao {
    @Query("SELECT * FROM movies")
    suspend fun getList(): List<MovieEntity>


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: MovieEntity)


    @Query("DELETE FROM movies")
    suspend fun deleteAll()

    @Query("SELECT rate FROM movies WHERE id = :movieId LIMIT 1")
    suspend fun getRatingForMovie(movieId: Int): Int?

    // Nuevas consultas para favoritos
    @Query("SELECT * FROM movies WHERE isFavorite = 1 ORDER BY favoritedAt DESC")
    suspend fun getFavorites(): List<MovieEntity>

    @Query("UPDATE movies SET isFavorite = :isFavorite, favoritedAt = :favoritedAt WHERE id = :movieId")
    suspend fun updateFavorite(movieId: Int, isFavorite: Boolean, favoritedAt: Long?)

    @Query("SELECT * FROM movies WHERE id = :movieId LIMIT 1")
    suspend fun getMovieById(movieId: Int): MovieEntity?

}