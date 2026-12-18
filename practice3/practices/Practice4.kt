package com.example.practice3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.activity.viewModels
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

class Counter : ViewModel() {
    var count by mutableIntStateOf(0)

    fun increment() {
        count++
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(Modifier.safeDrawingPadding().padding(24.dp)) {
                Text("Счётчик: ${counter.count}")
                Button(onClick = { counter.increment() }) { Text("Увеличить") }
            }
        }
    }

    private val counter by viewModels<Counter>()
}
