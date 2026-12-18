package com.example.practice3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val nav = rememberNavController()
            NavHost(nav, "Home", Modifier.safeDrawingPadding().padding(24.dp)) {
                composable("Home") {
                    Button(onClick = { nav.navigate("Details") }) { Text("Подробнее") }
                }
                composable("Details") {
                    Column {
                        Text("Это второй экран")
                        Button(onClick = { nav.popBackStack() }) { Text("Назад") }
                    }
                }
            }
        }
    }
}
