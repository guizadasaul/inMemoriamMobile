package com.calyrsoft.ucbp1.features.movie.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey()
    @ColumnInfo(name = "id")
    var id: Int = 0,

    @ColumnInfo(name = "rate")
    var rate: Int = 0,

    @ColumnInfo(name = "title")
    var title: String? = "",

    // Nuevo campo para marcar favorito (Room almacena Boolean como INTEGER)
    @ColumnInfo(name = "isFavorite")
    var isFavorite: Boolean = false,

    // Timestamp en millis cuando fue marcado como favorito (nullable)
    @ColumnInfo(name = "favoritedAt")
    var favoritedAt: Long? = null

)
