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
fun StatsSection() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF8FA8FF))
            .padding(16.dp),

        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.libro),
                contentDescription = "Cursos",
                modifier = Modifier.size(24.dp)
            )

            Text(text = "12")
            Text(text = "Cursos")
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.check),
                contentDescription = "Progreso",
                modifier = Modifier.size(24.dp)
            )

            Text(text = "85%")
            Text(text = "Progreso")
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.estrella),
                contentDescription = "Logros",
                modifier = Modifier.size(24.dp)
            )

            Text(text = "3")
            Text(text = "Logros")
        }
    }
}