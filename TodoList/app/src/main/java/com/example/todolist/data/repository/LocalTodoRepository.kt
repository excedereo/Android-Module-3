package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class LocalTodoRepository(data: List<TodoItemDto>) : TodoRepository {
    // Файл задаёт начальные значения. Отметки меняем только в памяти.
    private var tasks = data.map { item ->
        TodoItem(item.id, item.title, item.description, item.isCompleted)
    }

    override suspend fun getTodos(): List<TodoItem> {
        return tasks
    }

    override suspend fun toggleTodo(id: Int) {
        tasks = tasks.map { task ->
            if (task.id == id) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }
    }
}
