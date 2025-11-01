package com.calyrsoft.ucbp1.features.login.data.datasource

class LoginRemoteDataSource {
    // Simulación de autenticación remota. En etapas posteriores aquí se consumirá un API.
    suspend fun authenticate(username: String, password: String): Result<String> {
        return if (username.isNotBlank() && password.isNotBlank()) {
            // Generamos un token simulado
            Result.success("token_${username}_123")
        } else {
            Result.failure(Exception("Credenciales inválidas"))
        }
    }
}

