package com.example.calculadora20

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraApp { resultado ->
                val intent = Intent(this, ResultadoActivity::class.java)
                intent.putExtra("resultado", resultado)
                startActivity(intent)
            }
        }
    }

}

//Metodos de las operaciones
fun sumar(a: Double, b: Double): Double{
    return a + b
}


fun restar(a: Double, b: Double): Double{
    return a - b
}

fun multiplicar(a: Double, b: Double): Double{
    return a * b
}

fun dividir(a: Double, b: Double): String{
    return if(b == 0.0){
        "Error al dividir por 0"
    }else{
        (a / b).toString()
    }
}

@Composable
fun CalculadoraApp(onResultado: (String) -> Unit) {
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = numero1,
            onValueChange = { numero1 = it },
            label = { Text("Número 1", color = Color.Black) },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Blue,
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color.Blue
            )
        )

        OutlinedTextField(
            value = numero2,
            onValueChange = { numero2 = it },
            label = { Text("Número 2", color = Color.Black) },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Blue,
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color.Blue
            )
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = {
                val n1 = numero1.toDoubleOrNull() ?: 0.0
                val n2 = numero2.toDoubleOrNull() ?: 0.0
                val res = sumar(n1 , n2).toString()
                onResultado(res)
            }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFA726),
                    contentColor = Color.Black
                )
            ) { Text("Sumar", fontSize = 20.sp) }

            Button(onClick = {
                val n1 = numero1.toDoubleOrNull() ?: 0.0
                val n2 = numero2.toDoubleOrNull() ?: 0.0
                val res = restar(n1 , n2).toString()
                onResultado(res)
            }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFA726),
                    contentColor = Color.Black
                )
            ) { Text("Restar", fontSize = 20.sp) }

            Button(onClick = {
                val n1 = numero1.toDoubleOrNull() ?: 0.0
                val n2 = numero2.toDoubleOrNull() ?: 0.0
                val res = multiplicar(n1 , n2).toString()
                onResultado(res)
            }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFA726),
                    contentColor = Color.Black
                )
            ) { Text("Multiplicar", fontSize = 20.sp) }

            Button(onClick = {
                val n1 = numero1.toDoubleOrNull() ?: 0.0
                val n2 = numero2.toDoubleOrNull() ?: 0.0
                val res = dividir(n1 , n2).toString()
                onResultado(res)
                onResultado(res)
            }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFA726),
                    contentColor = Color.Black
                )
            ) { Text("Dividir", fontSize = 20.sp) }
        }

    }

}

