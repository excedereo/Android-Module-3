package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val currentTasks = MutableStateFlow<List<TodoItem>>(emptyList())
    val tasks = currentTasks.asStateFlow()

    init {
        viewModelScope.launch {
            currentTasks.value = getTodos()
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            currentTasks.value = getTodos()
        }
    }
}

