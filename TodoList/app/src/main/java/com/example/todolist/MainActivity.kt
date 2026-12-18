package com.example.todolist

import android.os.Bundle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.todolist.navigation.TodoNavigation
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    private val model by viewModels<TodoViewModel> {
        viewModelFactory {
            initializer {
                // Обе операции работают с одним и тем же списком.
                val source = TodoJsonDataSource()
                val tasks = source.readTasks(assets.open("todos.json"))
                val repository = LocalTodoRepository(tasks)
                TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val tasks by model.tasks.collectAsState()
            val colors = lightColorScheme(
                primary = Color(0xFF006B60),
                background = Color(0xFFF3F7F6),
                surface = Color.White
            )
            MaterialTheme(colorScheme = colors) {
                Surface(Modifier.fillMaxSize(), color = colors.background) {
                    Box(Modifier.safeDrawingPadding()) {
                        TodoNavigation(tasks, model::toggle)
                    }
                }
            }
        }
    }
}

