package com.example.send_kotlin_for_testing_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.send_kotlin_for_testing_app.data.network.NetworkModule
import com.example.send_kotlin_for_testing_app.data.repository.JUnitExecutorRepository
import com.example.send_kotlin_for_testing_app.ui.screen.MainScreen
import com.example.send_kotlin_for_testing_app.ui.theme.SendKotlinForTestingAppTheme
import com.example.send_kotlin_for_testing_app.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SendKotlinForTestingAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JUnitExecutorApp()
                }
            }
        }
    }
}

@Composable
fun JUnitExecutorApp() {
    val repository = JUnitExecutorRepository(NetworkModule.jUnitExecutorApi)
    val viewModel: MainViewModel = viewModel { MainViewModel(repository) }
    
    val uiState by viewModel.uiState.collectAsState()
    
    MainScreen(
        uiState = uiState,
        onCodeChange = viewModel::updateCode,
        onExecuteCode = viewModel::executeCode,
        onClearAll = viewModel::clearAll,
        onClearError = viewModel::clearError
    )
}