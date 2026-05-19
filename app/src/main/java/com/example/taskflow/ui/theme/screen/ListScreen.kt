package com.example.taskflow.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskflow.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    taskViewModel: TaskViewModel,
    onOpen: (Int) -> Unit,
    onCreate: () -> Unit
) {
    val tasks by taskViewModel.tasks.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text("Tareas") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreate) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (tasks.isEmpty()) {
                Text("No hay tareas hechas por el momento, usa + para crear una.")
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(tasks, key = { it.id }) { task ->
                        TaskItem(
                            task = task,
                            onDelete = { taskViewModel.deleteTask(task) },
                            onComplete = { taskViewModel.completeTask(task) },
                            onClick = { onOpen(task.id) }
                        )
                        Spacer(Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}


