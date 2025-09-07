package uz.shahboz.todoapp.di

import android.app.Application
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import uz.shahboz.todoapp.model.local.TodoDao
import uz.shahboz.todoapp.model.local.TodoDatabase
import uz.shahboz.todoapp.repository.ToDoRepository
import uz.shahboz.todoapp.repository.ToDoRepositoryImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @[Singleton Provides]
    fun provideTodoDatabase(app: Application): TodoDatabase {
        return Room.databaseBuilder(
            app,
            TodoDatabase::class.java,
            "todo_db"
        ).build()
    }

    @[Singleton Provides]
    fun provideTodoDao(db: TodoDatabase): TodoDao {
        return db.todoDao()
    }

    @[Singleton Provides]
    fun provideTodoRepository(dao: TodoDao): ToDoRepository {
        return ToDoRepositoryImpl(dao)
    }

}