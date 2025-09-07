package uz.shahboz.todoapp.repository

import kotlinx.coroutines.flow.Flow
import uz.shahboz.todoapp.model.local.TodoDao
import uz.shahboz.todoapp.model.local.TodoEntity

class ToDoRepositoryImpl(
    private val dao: TodoDao
) : ToDoRepository {
    override suspend fun insertTodo(todo: TodoEntity) {
        dao.insertTodo(todo)
    }

    override suspend fun deleteTodo(todo: TodoEntity) {
        dao.deleteTodo(todo)
    }

    override suspend fun updateTodo(todo: TodoEntity) {
        dao.updateTodo(todo)
    }

    override suspend fun getTodoById(id: Int): TodoEntity {
        return dao.getTodoById(id)
    }

    override fun getTodos(): Flow<List<TodoEntity>> {
        return dao.getAllTodos()
    }
}