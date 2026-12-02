package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavigation(viewModel: TodoViewModel) {
    val navController = rememberNavController()
    val todos by viewModel.todos.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            TodoListScreen(
                todos = todos,
                onTodoClick = { id ->
                    navController.navigate("details/$id")
                },
                onToggle = { id ->
                    viewModel.toggleTodo(id)
                }
            )
        }

        composable(
            route = "details/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id")
            val todo = todos.find { it.id == id }

            if (todo != null) {
                TodoDetailScreen(
                    todo = todo,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}