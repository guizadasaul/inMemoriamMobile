package com.calyrsoft.ucbp1.features.movie.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.movie.domain.model.MovieModel
import com.calyrsoft.ucbp1.features.movie.domain.usecase.FetchPopularMoviesUseCase
import com.calyrsoft.ucbp1.features.movie.domain.usecase.RateMovieUseCase
import com.calyrsoft.ucbp1.features.movie.domain.usecase.GetFavoritesUseCase
import com.calyrsoft.ucbp1.features.movie.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PopularMoviesViewModel(
    private val fetchPopularMovies: FetchPopularMoviesUseCase,
    private val rateMovieUseCase: RateMovieUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
): ViewModel() {

    sealed class UiState {
        object Loading : UiState()
        data class Success(
            val movies: List<MovieModel>,
            val filterGenre: Int? = null,
            val showOnlyFavorites: Boolean = false,
            val sortByRatingDesc: Boolean = true
        ) : UiState()
        data class Error(val message: String) : UiState()
    }

    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    private var cachedMovies: List<MovieModel> = emptyList()

    fun fetchPopularMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = UiState.Loading
            val result = fetchPopularMovies.invoke()
            result.fold(
                onSuccess = {
                    cachedMovies = it
                    _state.value = UiState.Success(applyFilters(it))
                },
                onFailure = {
                    _state.value = UiState.Error(it.message.toString())
                }
            )
        }
    }

    fun rateMovie(movieId: Int, rating: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = UiState.Loading
            val result = rateMovieUseCase.invoke(movieId, rating)
            result.fold(
                onSuccess = {
                    // actualizar cache localmente
                    cachedMovies = cachedMovies.map { if (it.id == movieId) it.copy(rating = rating) else it }
                    _state.value = UiState.Success(applyFilters(cachedMovies),
                        getCurrentFilter(), getCurrentOnlyFavorites(), getCurrentSortDesc())
                },
                onFailure = {
                    _state.value = UiState.Error(it.message.toString())
                }
            )
        }
    }

    private fun getCurrentFilter(): Int? {
        return (state.value as? UiState.Success)?.filterGenre
    }
    private fun getCurrentOnlyFavorites(): Boolean {
        return (state.value as? UiState.Success)?.showOnlyFavorites ?: false
    }
    private fun getCurrentSortDesc(): Boolean {
        return (state.value as? UiState.Success)?.sortByRatingDesc ?: true
    }

    fun setFilterGenre(genreId: Int?) {
        viewModelScope.launch(Dispatchers.Default) {
            _state.value = when (val s = state.value) {
                is UiState.Success -> s.copy(movies = applyFilters(cachedMovies, genreId, s.showOnlyFavorites, s.sortByRatingDesc), filterGenre = genreId)
                else -> UiState.Success(applyFilters(cachedMovies, genreId, getCurrentOnlyFavorites(), getCurrentSortDesc()), genreId, getCurrentOnlyFavorites(), getCurrentSortDesc())
            }
        }
    }

    fun setShowOnlyFavorites(onlyFavorites: Boolean) {
        viewModelScope.launch(Dispatchers.Default) {
            _state.value = when (val s = state.value) {
                is UiState.Success -> s.copy(movies = applyFilters(cachedMovies, s.filterGenre, onlyFavorites, s.sortByRatingDesc), showOnlyFavorites = onlyFavorites)
                else -> UiState.Success(applyFilters(cachedMovies, getCurrentFilter(), onlyFavorites, getCurrentSortDesc()), getCurrentFilter(), onlyFavorites, getCurrentSortDesc())
            }
        }
    }

    fun toggleSortByRating() {
        viewModelScope.launch(Dispatchers.Default) {
            _state.value = when (val s = state.value) {
                is UiState.Success -> s.copy(movies = applyFilters(cachedMovies, s.filterGenre, s.showOnlyFavorites, !s.sortByRatingDesc), sortByRatingDesc = !s.sortByRatingDesc)
                else -> UiState.Success(applyFilters(cachedMovies), null, false, false)
            }
        }
    }

    private fun applyFilters(
        movies: List<MovieModel>,
        filterGenre: Int? = getCurrentFilter(),
        onlyFavorites: Boolean = getCurrentOnlyFavorites(),
        sortDesc: Boolean = getCurrentSortDesc()
    ): List<MovieModel> {
        var result = movies
        if (onlyFavorites) {
            result = result.filter { it.isFavorite }
        }
        if (filterGenre != null) {
            result = result.filter { it.genreIds.contains(filterGenre) }
        }
        result = if (sortDesc) result.sortedByDescending { it.rating } else result.sortedBy { it.rating }
        return result
    }

    fun fetchFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = UiState.Loading
            val result = getFavoritesUseCase.invoke()
            result.fold(
                onSuccess = {
                    cachedMovies = it
                    _state.value = UiState.Success(applyFilters(it))
                },
                onFailure = {
                    _state.value = UiState.Error(it.message.toString())
                }
            )
        }
    }

    fun toggleFavorite(movieId: Int, favorite: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = toggleFavoriteUseCase.invoke(movieId, favorite)
            result.fold(
                onSuccess = {
                    // update cache: set isFavorite and favoritedAt
                    val now = if (favorite) System.currentTimeMillis() else null
                    cachedMovies = cachedMovies.map { if (it.id == movieId) it.copy(isFavorite = favorite, favoritedAt = now) else it }
                    _state.value = UiState.Success(applyFilters(cachedMovies), getCurrentFilter(), getCurrentOnlyFavorites(), getCurrentSortDesc())
                },
                onFailure = {
                    _state.value = UiState.Error(it.message.toString())
                }
            )
        }
    }

}