package com.example.yesica_diseo2.ui.sections



import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ButtonsSection() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFFF9800)),

        horizontalArrangement = Arrangement.Center
    ) {

        Button(
            onClick = { }
        ) {
            Text(text = "Ver detalles")
        }

        Spacer(modifier = Modifier.width(12.dp))

        Button(
            onClick = { }
        ) {
            Text(text = "Continuar")
        }
    }
}