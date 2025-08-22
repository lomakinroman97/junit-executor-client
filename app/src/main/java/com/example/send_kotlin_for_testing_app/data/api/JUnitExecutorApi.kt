package com.example.send_kotlin_for_testing_app.data.api

import com.example.send_kotlin_for_testing_app.data.model.ExecuteRequest
import com.example.send_kotlin_for_testing_app.data.model.ExecuteResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface JUnitExecutorApi {
    @POST("api/execute")
    suspend fun executeCode(@Body request: ExecuteRequest): ExecuteResponse
}
