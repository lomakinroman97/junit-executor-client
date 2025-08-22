package com.example.send_kotlin_for_testing_app.data.model

import com.google.gson.annotations.SerializedName

// Request model
data class ExecuteRequest(
    @SerializedName("code")
    val code: String
)

// Response models
data class ExecuteResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("testResults")
    val testResults: List<TestResult>,
    @SerializedName("originalCode")
    val originalCode: String,
    @SerializedName("generatedTestCode")
    val generatedTestCode: String,
    @SerializedName("codeExecutionResult")
    val codeExecutionResult: CodeExecutionResult,
    @SerializedName("error")
    val error: String?,
    @SerializedName("details")
    val details: String?
)

data class TestResult(
    @SerializedName("testName")
    val testName: String,
    @SerializedName("status")
    val status: String, // PASSED, FAILED, SKIPPED, WARNING
    @SerializedName("assertions")
    val assertions: List<String>,
    @SerializedName("errorMessage")
    val errorMessage: String?
)

data class CodeExecutionResult(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("output")
    val output: String,
    @SerializedName("error")
    val error: String?,
    @SerializedName("details")
    val details: String?,
    @SerializedName("executionTime")
    val executionTime: Long
)
