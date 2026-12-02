package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(
    todo: TodoItem,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = todo.title,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = todo.description,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = if (todo.isCompleted) {
                "Статус: выполнено"
            } else {
                "Статус: не выполнено"
            }
        )

        Button(onClick = onBack) {
            Text("Назад")
        }
    }
}