package com.calyrsoft.ucbp1.features.login.domain.usecase

import com.calyrsoft.ucbp1.features.login.domain.model.LoginModel
import com.calyrsoft.ucbp1.features.login.domain.repository.ILoginRepository
import kotlinx.coroutines.delay

class LoginUseCase(
    private val repository: ILoginRepository
) {
    suspend fun invoke(username: String, password: String): Result<LoginModel> {
        // Simulamos latencia
        delay(800)
        return repository.login(username, password)
    }
}

