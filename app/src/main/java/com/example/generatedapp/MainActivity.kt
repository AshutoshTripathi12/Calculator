package com.example.generatedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.generatedapp.ui.theme.GeneratedAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GeneratedAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    CalculatorApp()
                }
            }
        }
    }
}

@Composable
fun CalculatorApp() {
    var input by remember { mutableStateOf("0") }
    var operation by remember { mutableStateOf("") }
    var firstOperand by remember { mutableStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Result Display
        Text(
            text = input,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Right,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(16.dp)
        )

        // Number and Operator Buttons
        CalculatorButtonRow(
            numbers = listOf("7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", ".", "=", "+")
        ) { buttonText ->
            when (buttonText) {
                "=" -> {
                    if (operation.isNotEmpty() && input.isNotEmpty()) {
                        try {
                            val secondOperand = input.toDouble()
                            val result = when (operation) {
                                "+" -> firstOperand + secondOperand
                                "-" -> firstOperand - secondOperand
                                "*" -> firstOperand * secondOperand
                                "/" -> firstOperand / secondOperand
                                else -> 0.0
                            }
                            input = result.toString()
                            operation = ""
                            firstOperand = 0.0
                        } catch (e: Exception) {
                            input = "Error"
                        }
                    }
                }
                "+" , "-" , "*" , "/" -> {
                    if(input.isNotEmpty()){
                        firstOperand = input.toDouble()
                        operation = buttonText
                        input = ""
                    }
                }
                "." -> {
                    if (!input.contains(".")) {
                        input += "."
                    }
                }
                else -> {
                    input = if (input == "0") buttonText else input + buttonText
                }
            }
        }
    }
}


@Composable
fun CalculatorButtonRow(numbers: List<String>, onClick: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        numbers.forEach { number ->
            Button(onClick = { onClick(number) }) {
                Text(number)
            }
        }
    }
}