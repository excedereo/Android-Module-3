package com.example.practice3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.*
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val size = calculateWindowSizeClass(this@MainActivity)
            Screen(size.widthSizeClass)
        }
    }
}

@Composable
fun Screen(width: WindowWidthSizeClass) {
    val layout = Modifier.safeDrawingPadding().padding(16.dp)
    when (width) {
        WindowWidthSizeClass.Compact -> Column(layout) {
            Text("Книга")
            Text("Автор и описание")
        }
        else -> Row(layout) {
            Text("Книга", Modifier.weight(1f))
            Text("Автор и описание", Modifier.weight(1f))
        }
    }
}
