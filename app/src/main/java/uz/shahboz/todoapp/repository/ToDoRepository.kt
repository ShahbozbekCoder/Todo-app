package uz.shahboz.todoapp.repository

import kotlinx.coroutines.flow.Flow
import uz.shahboz.todoapp.model.local.TodoEntity

interface ToDoRepository {

    suspend fun insertTodo(todo: TodoEntity)

    suspend fun deleteTodo(todo: TodoEntity)

    suspend fun updateTodo(todo: TodoEntity)

    suspend fun getTodoById(id: Int): TodoEntity

    fun getTodos(): Flow<List<TodoEntity>>

}