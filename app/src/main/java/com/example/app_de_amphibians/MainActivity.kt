package com.example.app_de_amphibians

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface {
                val viewModel: AmphibiansViewModel = viewModel()
                HomeScreen(amphibiansUiState = viewModel.amphibiansUiState)
            }
        }
    }
}