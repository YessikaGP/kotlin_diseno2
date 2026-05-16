package com.example.yesica_diseo2.ui.sections

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
fun HeaderSection() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF8FA8FF))
            .padding(16.dp),

        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = R.drawable.campana),
            contentDescription = "Campana",
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = "Dashboard Estudiantil"
        )

        Image(
            painter = painterResource(id = R.drawable.usuario),
            contentDescription = "Usuario",
            modifier = Modifier.size(24.dp)
        )
    }
}