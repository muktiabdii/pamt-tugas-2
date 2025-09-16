package com.example.pamt2_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pamt2_app.ui.calculator.CalculatorScreen
import com.example.pamt2_app.ui.calculator.CalculatorViewModel
import com.example.pamt2_app.ui.theme.Pamt2appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Pamt2appTheme {
                val calculatorViewModel = CalculatorViewModel()
                CalculatorScreen(viewModel = calculatorViewModel)
            }
        }
    }
}