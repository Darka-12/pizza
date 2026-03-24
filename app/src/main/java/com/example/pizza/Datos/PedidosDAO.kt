package com.example.pizza.Datos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PedidosDAO {
    @Query("SELECT * FROM pedidos")
    fun getAllpedidos(): Flow<List<Pedidos>>

    @Insert
    fun insert (pedidos: Pedidos)
}