package com.example.todolist

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TodoTest {
    private val json = requireNotNull(javaClass.getResourceAsStream("/todos.json"))
    private val repository = LocalTodoRepository(TodoJsonDataSource().readTasks(json))
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        assertEquals(3, getTodos().size)
    }

    @Test
    fun toggleChangesOnlySelectedTask() = runBlocking {
        val before = getTodos()
        toggleTodo(1)
        val after = getTodos()

        assertFalse(before[0].isCompleted)
        assertTrue(after[0].isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        toggleTodo(1)
        assertEquals(before, getTodos())
    }
}

