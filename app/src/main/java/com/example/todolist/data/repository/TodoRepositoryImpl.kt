package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var todos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        return withContext(Dispatchers.IO) {
            todos ?: dataSource.getTodos().map { dto ->
                TodoItem(
                    id = dto.id,
                    title = dto.title,
                    description = dto.description,
                    isCompleted = dto.isCompleted
                )
            }.also {
                todos = it
            }
        }
    }

    override suspend fun toggleTodo(id: Int) {
        todos = getTodos().map { todo ->
            if (todo.id == id) {
                todo.copy(
                    isCompleted = !todo.isCompleted
                )
            } else {
                todo
            }
        }
    }
}