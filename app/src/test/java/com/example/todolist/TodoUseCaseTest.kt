package com.example.todolist

import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TodoUseCaseTest {

    private class FakeTodoRepository : TodoRepository {

        private var todos = listOf(
            TodoItem(1, "Купить молоко",
                "2 литра, обезжиренное", false),
            TodoItem(2, "Позвонить маме",
                "Спросить про выходные", true),
            TodoItem(3, "Сделать ДЗ по Android",
                "Clean Architecture + Compose", false)
        )

        override suspend fun getTodos(): List<TodoItem> {
            return todos
        }

        override suspend fun toggleTodo(id: Int) {
            todos = todos.map { todo ->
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

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        val repository = FakeTodoRepository()
        val useCase = GetTodosUseCase(repository)

        val result = useCase()

        assertEquals(3, result.size)
    }

    @Test
    fun toggleTodoChangesCompletedStatus() = runBlocking {
        val repository = FakeTodoRepository()
        val useCase = ToggleTodoUseCase(repository)

        assertFalse(repository.getTodos().first().isCompleted)

        useCase(1)

        assertTrue(repository.getTodos().first().isCompleted)
    }
}