package com.example.todoapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.TodoItem
import com.example.todoapp.repository.TodoRepository
import kotlinx.coroutines.launch

class TodoViewModel(private val repository: TodoRepository) : ViewModel() {

    // Expose as LiveData as per requirements
    val allTodos: LiveData<List<TodoItem>> = repository.allTodos.asLiveData()

    fun insert(todo: TodoItem) = viewModelScope.launch {
        repository.insert(todo)
    }

    fun update(todo: TodoItem) = viewModelScope.launch {
        repository.update(todo)
    }

    fun delete(todo: TodoItem) = viewModelScope.launch {
        repository.delete(todo)
    }
}

class TodoViewModelFactory(private val repository: TodoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
