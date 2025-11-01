package com.calyrsoft.ucbp1.features.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.login.domain.usecase.LoginUseCase
import com.calyrsoft.ucbp1.features.login.domain.model.LoginModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    sealed class LoginState {
        object Init : LoginState()
        object Loading : LoginState()
        class Error(val message: String) : LoginState()
        class Success(val session: LoginModel) : LoginState()
    }

    private val _state = MutableStateFlow<LoginState>(LoginState.Init)
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = LoginState.Loading
            val result = loginUseCase.invoke(username, password)
            result.fold(
                onSuccess = { session ->
                    _state.value = LoginState.Success(session)
                },
                onFailure = { err ->
                    _state.value = LoginState.Error(err.message.toString())
                }
            )
        }
    }
}

