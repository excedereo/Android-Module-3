package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoCard

@Composable
fun TodoListScreen(
    tasks: List<TodoItem>,
    onToggle: (Int) -> Unit,
    onOpen: (Int) -> Unit
) {
    val completed = tasks.count { it.isCompleted }
    LazyColumn(
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Мои задачи", style = MaterialTheme.typography.headlineMedium)
            Text("Выполнено $completed из ${tasks.size}", color = MaterialTheme.colorScheme.primary)
        }
        items(tasks, key = { it.id }) { task ->
            TodoCard(task, onToggle, onOpen)
        }
    }
}
