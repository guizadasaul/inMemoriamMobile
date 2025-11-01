package com.calyrsoft.ucbp1.features.login.data.repository

import com.calyrsoft.ucbp1.features.login.data.datasource.LoginRemoteDataSource
import com.calyrsoft.ucbp1.features.login.domain.model.LoginModel
import com.calyrsoft.ucbp1.features.login.domain.repository.ILoginRepository

class LoginRepository(
    private val remoteDataSource: LoginRemoteDataSource
) : ILoginRepository {
    override suspend fun login(username: String, password: String): Result<LoginModel> {
        if (username.isEmpty() || password.isEmpty()) {
            return Result.failure(Exception("Usuario y contraseña no pueden estar vacíos"))
        }

        val response = remoteDataSource.authenticate(username, password)
        response.fold(
            onSuccess = { token ->
                return Result.success(LoginModel(username = username, token = token))
            },
            onFailure = { e ->
                return Result.failure(e)
            }
        )
    }
}

