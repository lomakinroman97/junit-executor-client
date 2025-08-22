package com.example.send_kotlin_for_testing_app.data.repository

import com.example.send_kotlin_for_testing_app.data.api.JUnitExecutorApi
import com.example.send_kotlin_for_testing_app.data.model.ExecuteRequest
import com.example.send_kotlin_for_testing_app.data.model.ExecuteResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class JUnitExecutorRepository(
    private val api: JUnitExecutorApi
) {
    suspend fun executeCode(code: String): Result<ExecuteResponse> = withContext(Dispatchers.IO) {
        try {
            val request = ExecuteRequest(code = code)
            val response = api.executeCode(request)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
