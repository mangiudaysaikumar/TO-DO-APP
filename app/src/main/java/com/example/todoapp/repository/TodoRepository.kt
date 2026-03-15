package com.example.todoapp.repository

import com.example.todoapp.data.TodoDao
import com.example.todoapp.data.TodoItem
import kotlinx.coroutines.flow.Flow

class TodoRepository(private val todoDao: TodoDao) {

    val allTodos: Flow<List<TodoItem>> = todoDao.getAllTodos()

    fun searchTodos(query: String): Flow<List<TodoItem>> {
        return todoDao.searchTodos(query)
    }

    suspend fun insert(todo: TodoItem) {
        todoDao.insertTodo(todo)
    }

    suspend fun update(todo: TodoItem) {
        todoDao.updateTodo(todo)
    }

    suspend fun delete(todo: TodoItem) {
        todoDao.deleteTodo(todo)
    }
}
