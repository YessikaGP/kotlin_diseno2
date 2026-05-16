package com.example.yesica_diseo2.ui.sections

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.yesica_diseo2.R

@Composable
fun InfoSection() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF4CAF50))
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.curso),
                    contentDescription = "Curso",
                    modifier = Modifier.size(20.dp)
                )

                Text(
                    text = " Curso actual"
                )
            }

            Text(text = ">")
        }

        Text(text = "Desarrollo Android con Compose")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.calendario),
                    contentDescription = "Calendario",
                    modifier = Modifier.size(20.dp)
                )

                Text(
                    text = " Próxima clase"
                )
            }

            Text(text = ">")
        }

        Text(text = "Martes, 21 de mayo - 10:00 AM")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.grafica),
                    contentDescription = "Gráfica",
                    modifier = Modifier.size(20.dp)
                )

                Text(
                    text = " Calificación actual"
                )
            }

            Text(text = ">")
        }

        Text(text = "9.2 / 10")
    }
}