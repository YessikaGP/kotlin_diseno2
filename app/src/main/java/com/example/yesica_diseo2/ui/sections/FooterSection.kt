package com.example.yesica_diseo2.ui.sections


import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun FooterSection() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF8FA8FF))
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "ⓘ")

        Text(
            text = "Sigue practicando y construye\n grandes aplicaciones con Compose."
        )
    }
}