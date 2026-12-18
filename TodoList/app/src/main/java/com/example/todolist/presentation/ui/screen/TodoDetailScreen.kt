package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem, onBack: () -> Unit) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(task.title, style = MaterialTheme.typography.headlineMedium)
        Text(task.description, style = MaterialTheme.typography.bodyLarge)
        val status = if (task.isCompleted) "Выполнено" else "Не выполнено"
        Text("Статус: $status", color = MaterialTheme.colorScheme.primary)
        Button(onClick = onBack) {
            Text("Назад")
        }
    }
}
