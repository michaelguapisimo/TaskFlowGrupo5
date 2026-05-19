package com.example.taskflow.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskflow.model.Task
import com.example.taskflow.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    taskId: Int,
    taskViewModel: TaskViewModel,
    onDone: () -> Unit,
    onCancel: () -> Unit
) {
    val existing = taskViewModel.getTaskById(taskId)

    var title by remember { mutableStateOf(existing?.title ?: "") }
    var description by remember { mutableStateOf(existing?.description ?: "") }

    Scaffold(
        topBar = { TopAppBar(title = { Text(if (existing == null) "Nueva tarea" else "Editar tu tarea") }) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Row {
                Button(onClick = {
                    val trimmedTitle = title.trim()
                    if (trimmedTitle.isEmpty()) return@Button

                    if (existing == null) {
                        taskViewModel.addTask(trimmedTitle, description.trim())
                    } else {
                        val updated = Task(
                            id = existing.id,
                            title = trimmedTitle,
                            description = description.trim(),
                            isCompleted = existing.isCompleted
                        )
                        taskViewModel.updateTask(updated)
                    }
                    onDone()
                }) {
                    Text("Guardar")
                }

                Spacer(Modifier.width(8.dp))

                OutlinedButton(onClick = onCancel) {
                    Text("Cancelar")
                }
            }
        }
    }
}

