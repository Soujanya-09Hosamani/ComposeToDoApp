package com.example.to_doapp.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.to_doapp.Todo

@Dao
interface TodoDao {

    // to order by latest one first do: "SELECT * FROM TODO ORDER BY createdAt DESC"
    @Query("SELECT * FROM TODO")
    fun getAllTodo() : LiveData<List<Todo>>

    @Insert
    fun addTodo(todo : Todo)

    @Query("DELETE FROM TODO where id = :id")
    fun deletetodo(id : Int)

}