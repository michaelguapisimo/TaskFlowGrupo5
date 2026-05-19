package com.example.taskflow.viewmodel

import androidx.lifecycle.ViewModel
import com.example.taskflow.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    fun addTask(title: String, description: String) {
        val currentList = _tasks.value.toMutableList()

        val newTask = Task(
            id = currentList.size + 1,
            title = title,
            description = description
        )

        currentList.add(newTask)

        _tasks.value = currentList
    }

    fun deleteTask(task: Task) {
        _tasks.value = _tasks.value - task
    }

    fun completeTask(task: Task) {
        _tasks.value = _tasks.value.map {
            if (it.id == task.id) {
                it.copy(isCompleted = true)
            } else {
                it
            }
        }
    }

    fun getTaskById(id: Int): Task? = _tasks.value.find { it.id == id }

    fun updateTask(updated: Task) {
        _tasks.value = _tasks.value.map {
            if (it.id == updated.id) updated else it
        }
    }
}

