package com.example.send_kotlin_for_testing_app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.send_kotlin_for_testing_app.data.model.ExecuteResponse
import com.example.send_kotlin_for_testing_app.data.model.TestResult
import com.example.send_kotlin_for_testing_app.ui.theme.*

@Composable
fun ResultDisplay(
    response: ExecuteResponse,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Заголовок результатов
        Text(
            text = "Результаты тестирования",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Общий статус
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (response.success) SuccessGreen else ErrorRed
            )
        ) {
            Text(
                text = if (response.success) "✅ Успешно" else "❌ Ошибка",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Результаты тестов
        if (response.testResults.isNotEmpty()) {
            Text(
                text = "Тесты:",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            response.testResults.forEach { testResult ->
                TestResultCard(testResult = testResult)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // Результат выполнения кода
        response.codeExecutionResult?.let { executionResult ->
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Выполнение кода:",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (executionResult.success) SuccessGreen else ErrorRed
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = if (executionResult.success) "✅ Код выполнен" else "❌ Ошибка выполнения",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSecondary,
                        fontWeight = FontWeight.Bold
                    )
                    
                    if (executionResult.output.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Вывод: ${executionResult.output}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondary
                        )
                    }
                    
                    if (executionResult.executionTime > 0) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Время выполнения: ${executionResult.executionTime}ms",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondary
                        )
                    }
                }
            }
        }

        // Сгенерированный код тестов
        if (response.generatedTestCode.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Сгенерированный код тестов:",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = response.generatedTestCode,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(16.dp)
                )
            }
        }

        // Ошибки
        response.error?.let { error ->
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = ErrorRed
                )
            ) {
                Text(
                    text = "Ошибка: $error",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onError,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        response.details?.let { details ->
            if (details.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = WarningOrange
                    )
                ) {
                    Text(
                        text = "Детали: $details",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiary,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun TestResultCard(
    testResult: TestResult,
    modifier: Modifier = Modifier
) {
    val statusColor = when (testResult.status) {
        "PASSED" -> SuccessGreen
        "FAILED" -> ErrorRed
        "SKIPPED" -> WarningOrange
        "WARNING" -> WarningOrange
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = statusColor.copy(alpha = 0.1f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = testResult.testName,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                
                val statusIcon = when (testResult.status) {
                    "PASSED" -> "✅"
                    "FAILED" -> "❌"
                    "SKIPPED" -> "⏭️"
                    "WARNING" -> "⚠️"
                    else -> "❓"
                }
                
                Text(
                    text = "$statusIcon ${testResult.status}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = statusColor
                )
            }
            
            if (testResult.assertions.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                testResult.assertions.forEach { assertion ->
                    Text(
                        text = "• $assertion",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
            
            testResult.errorMessage?.let { errorMessage ->
                if (errorMessage.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Ошибка: $errorMessage",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ErrorRed
                    )
                }
            }
        }
    }
}
