package com.example.yesica_diseo2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.yesica_diseo2.ui.sections.ButtonsSection
import com.example.yesica_diseo2.ui.sections.FooterSection
import com.example.yesica_diseo2.ui.sections.HeaderSection
import com.example.yesica_diseo2.ui.sections.InfoSection
import com.example.yesica_diseo2.ui.sections.StatsSection
import com.example.yesica_diseo2.ui.sections.WelcomeSection


@Composable
fun DashboardScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F7FF)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .border(1.dp, Color(0xFFD6D9FF))
                .background(Color.White)
                .padding(16.dp)
        ) {
            HeaderSection()

            Spacer(modifier = Modifier.height(12.dp))

            WelcomeSection()

            Spacer(modifier = Modifier.height(12.dp))

            StatsSection()

            Spacer(modifier = Modifier.height(12.dp))

            InfoSection()

            Spacer(modifier = Modifier.height(12.dp))

            ButtonsSection()

            Spacer(modifier = Modifier.height(12.dp))

            FooterSection()
        }
    }
}
