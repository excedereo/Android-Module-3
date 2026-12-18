package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import java.io.InputStream

class TodoJsonDataSource {
    fun readTasks(file: InputStream): List<TodoItemDto> {
        val json = file.bufferedReader().use { it.readText() }
        val tasks = Gson().fromJson(json, Array<TodoItemDto>::class.java)
        return tasks.toList()
    }
}

