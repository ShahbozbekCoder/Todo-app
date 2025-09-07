package uz.shahboz.todoapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import uz.shahboz.todoapp.intent.TodoIntent
import uz.shahboz.todoapp.intent.TodoState
import uz.shahboz.todoapp.repository.ToDoRepository
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: ToDoRepository
) : ViewModel() {

    private val _state = MutableStateFlow(TodoState(repository.getTodos()))
    val state: StateFlow<TodoState> = _state

    fun onEvent(event: TodoIntent) {
        when (event) {
            is TodoIntent.AddTodo -> {
                viewModelScope.launch {
                    repository.insertTodo(event.todo)
                }
            }
            is TodoIntent.DeleteTodo -> {
                viewModelScope.launch {
                    repository.deleteTodo(event.todo)
                }
            }
            is TodoIntent.UpdateTodo -> {
                viewModelScope.launch {
                    repository.updateTodo(event.todo)
                }
            }
        }
    }
}