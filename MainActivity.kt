package com.example.trabajo03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MySuperDuperComplexLayout()
                }
            }
        }
    }
}

@Composable
fun MySuperDuperComplexLayout() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Encabezado
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Cyan)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Encabezado",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Caja 1 y Caja 2
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        ) {
            // Caja 1
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Yellow),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = "Caja 1", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {}) {
                    Text(text = "Acción")
                }
            }

            // Caja 2
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Green),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = "Caja 2", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {}) {
                    Text(text = "Acción")
                }
            }
        }

        // Lista de Elementos
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(16.dp)
        ) {
            Text(
                text = "Lista de Elementos",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            val elementos = listOf("Hamburguesa", "Pizza", "Tacos", "Sushi")

            elementos.forEach { elemento ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .background(Color.Gray, shape = RoundedCornerShape(20.dp))
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.List,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = elemento, fontSize = 16.sp)
                    }
                }
            }
        }

        // Pie de página
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Magenta)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Pie de página",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
