package com.example.yesica_diseo2.ui.sections



import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.yesica_diseo2.R


@Composable
fun WelcomeSection() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF4CAF50))
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "¡Hola, Estudiante!"
        )

        Image(
            painter = painterResource(id = R.drawable.saludo),
            contentDescription = "Saludo",
            modifier = Modifier.size(28.dp)
        )

        Text(
            text = "Aquí tienes un resumen de tu progreso."
        )
    }
}
@Preview
@Composable
fun MostrarSaludo(){
    WelcomeSection()
}