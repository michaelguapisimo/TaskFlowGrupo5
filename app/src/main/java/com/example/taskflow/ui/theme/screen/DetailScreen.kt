package com.example.taskflow.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskflow.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    taskId: Int,
    taskViewModel: TaskViewModel,
    onEdit: () -> Unit,
    onBack: () -> Unit
) {
    val task = taskViewModel.getTaskById(taskId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle") }
            )
        },
        floatingActionButton = {
            if (task != null) {
                FloatingActionButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                }
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (task == null) {
                Text("Tarea no encontrada")
            } else {
                Text(text = task.title, style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                Text(text = task.description)
                Spacer(Modifier.height(8.dp))
                Text(text = if (task.isCompleted) "Estado: Completada" else "Estado: Pendiente")
                Spacer(Modifier.height(16.dp))
                Row {
                    Button(onClick = { taskViewModel.deleteTask(task); onBack() }) {
                        Text("Eliminar")
                    }
                    Spacer(Modifier.width(8.dp))
                    if (!task.isCompleted) {
                        Button(onClick = { taskViewModel.completeTask(task); onBack() }) {
                            Text("Marcar completa")
                        }
                    }
                }
            }
        }
    }
}


