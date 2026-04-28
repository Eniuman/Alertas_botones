package com.example.alertas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContent {
            pantallaBotones()
        }
    }
}

@Composable
fun pantallaBotones(){

    var mostrarDialogo by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
        .fillMaxSize()
        .padding(45.dp)
    )
    {
        Button(
            onClick ={ println("Boton Utilizado")},
            modifier = Modifier.fillMaxWidth()) {Text("Botón simple") }
    }
    Spacer(modifier = Modifier.height(45.dp))

    Button(
        onClick = {mostrarDialogo = true},
        modifier = Modifier.fillMaxWidth()
    ) { Text("Mostrar Alerta")}

    if (mostrarDialogo){
        AlertDialog(
            onDismissRequest = {mostrarDialogo=false},
            title = {Text("Alerta")},
            text={Text("Este es un mensaje demasiado importante")},
            confirmButton = {
                Button(onClick = {mostrarDialogo= false}) {
                    Text("Aceptar")
                }
            }
        )
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla() {
    pantallaBotones()
}