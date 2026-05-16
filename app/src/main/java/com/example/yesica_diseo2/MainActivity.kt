package com.example.yesica_diseo2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.yesica_diseo2.ui.screens.DashboardScreen
import com.example.yesica_diseo2.ui.theme.Yesica_diseño2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Yesica_diseño2Theme {
                DashboardScreen()
            }
        }
    }
}

