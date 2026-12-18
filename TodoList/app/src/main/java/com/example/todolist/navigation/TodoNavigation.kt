package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen

@Composable
fun TodoNavigation(tasks: List<TodoItem>, onToggle: (Int) -> Unit) {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "list") {
        composable("list") {
            TodoListScreen(
                tasks = tasks,
                onToggle = onToggle,
                onOpen = { id -> nav.navigate("detail/$id") }
            )
        }

        // Передаём только номер задачи. Саму задачу берём из текущего списка.
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id")
            val task = tasks.find { it.id == id }
            if (task != null) {
                TodoDetailScreen(task, onBack = { nav.popBackStack() })
            }
        }
    }
}
