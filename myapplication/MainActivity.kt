
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Calculator()
        }
    }
}

@Composable
fun Calculator() {
    var first by remember { mutableStateOf("") }
    var second by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("Результат: ") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Калькулятор", fontSize = 28.sp)

        Spacer(modifier = Modifier.height(20.dp))

        BasicTextField(
            value = first,
            onValueChange = { first = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            decorationBox = { inner ->
                Column {
                    Text("Первое число")
                    inner()
                }
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        BasicTextField(
            value = second,
            onValueChange = { second = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            decorationBox = { inner ->
                Column {
                    Text("Второе число")
                    inner()
                }
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            listOf("+", "-", "*", "/").forEach { op ->
                Button(onClick = {
                    val a = first.toDoubleOrNull()
                    val b = second.toDoubleOrNull()

                    result = if (a == null || b == null) {
                        "Введите числа"
                    } else if (op == "/" && b == 0.0) {
                        "На ноль делить нельзя"
                    } else {
                        val answer = when (op) {
                            "+" -> a + b
                            "-" -> a - b
                            "*" -> a * b
                            else -> a / b
                        }
                        "Результат: $answer"
                    }
                }) {
                    Text(op)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(result, fontSize = 22.sp)
    }
}
