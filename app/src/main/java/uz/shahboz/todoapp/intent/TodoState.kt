package uz.shahboz.todoapp.intent

import kotlinx.coroutines.flow.Flow
import uz.shahboz.todoapp.model.local.TodoEntity

data class TodoState(
    val list: Flow<List<TodoEntity>>
)