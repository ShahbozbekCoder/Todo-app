package uz.shahboz.todoapp.view

import android.widget.Toast
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.Flow
import uz.shahboz.todoapp.intent.TodoIntent
import uz.shahboz.todoapp.model.local.TodoEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(list: Flow<List<TodoEntity>>, onEvent: (TodoIntent) -> Unit) {

    val mList = list.collectAsState(initial = emptyList()).value

    val context = LocalContext.current

    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var showDialog by remember {
        mutableStateOf(false)
    }

    Scaffold(topBar = {
        TopAppBar(title = { Text(text = "Todo App") })
    }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (mList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "No todos")
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(mList) { todo ->
                        var isChecked by remember {
                            mutableStateOf(todo.isCompleted)
                        }
                        Column(
                            modifier = Modifier
                                .combinedClickable(
                                    onClick = {
                                        isChecked = !isChecked
                                        onEvent.invoke(TodoIntent.UpdateTodo(todo.copy(isCompleted = isChecked)))
                                    },
                                    enabled = true,
                                    onLongClick = {
                                        showDialog = true
                                    }
                                )
                                .fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = todo.title)
                                Checkbox(checked = isChecked, onCheckedChange = { check ->
                                    isChecked = check
                                    onEvent.invoke(TodoIntent.UpdateTodo(todo.copy(isCompleted = check)))
                                })
                            }
                            HorizontalDivider()
                            if (showDialog) {
                                AlertDialog(
                                    onDismissRequest = {
                                        showDialog = false
                                    },
                                    title = { Text(text = "Delete") },
                                    text = { Text(text = "Are you sure you want to delete this todo?") },
                                    confirmButton = {
                                        Button(onClick = {
                                            onEvent.invoke(TodoIntent.DeleteTodo(todo))
                                            showDialog = false
                                        }) {
                                            Text(text = "Delete")
                                        }
                                    },
                                    dismissButton = {
                                        Button(onClick = {
                                            showDialog = false
                                        }) {
                                            Text(text = "Cancel")
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextField(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = { Text(text = "Title") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp)
                )
                Button(onClick = {
                    if (title.isEmpty()) {
                        Toast.makeText(
                            context,
                            "Title is empty",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@Button
                    }
                    onEvent.invoke(
                        TodoIntent.AddTodo(
                            TodoEntity(
                                title = title,
                                description = description,
                                isCompleted = false
                            )
                        )
                    )
                    title = ""
                }) {
                    Text(text = "Add")
                }
            }
        }
    }
}

@Composable
fun DeleteTodo(
    onEvent: (TodoIntent) -> Unit,
    todo: TodoEntity,
) {
    AlertDialog(
        onDismissRequest = { },
        title = { Text(text = "Delete") },
        text = { Text(text = "Are you sure you want to delete this todo?") },
        confirmButton = {
            Button(onClick = {
                onEvent.invoke(TodoIntent.DeleteTodo(todo))
            }) {
                Text(text = "Delete")
            }
        },
        dismissButton = {
            Button(onClick = { }) {
                Text(text = "Cancel")
            }
        }
    )
}