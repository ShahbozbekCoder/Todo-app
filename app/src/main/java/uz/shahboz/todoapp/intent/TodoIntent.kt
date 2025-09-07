package uz.shahboz.todoapp.intent

import uz.shahboz.todoapp.model.local.TodoEntity

sealed class TodoIntent {
    data class AddTodo(val todo: TodoEntity) : TodoIntent()
    data class DeleteTodo(val todo: TodoEntity) : TodoIntent()
    data class UpdateTodo(val todo: TodoEntity) : TodoIntent()
}