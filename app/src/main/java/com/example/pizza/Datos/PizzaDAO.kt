package com.example.pizza.Datos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PizzaDAO {
    @Query("SELECT * FROM pizzas")
    fun getAllpizzas(): Flow<List<Pizza>>

    @Query("SELECT COUNT(*) FROM pizzas")
    suspend fun getCount(): Int

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(pizza: Pizza)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert (pizza: Pizza)
}