package com.example.pizza.Datos

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity("pedidos",
    foreignKeys = [ForeignKey(
        entity = Pizza::class,
        parentColumns = ["id"],
        childColumns = ["id_pizza"],
        onDelete = ForeignKey.CASCADE
    )])
data class Pedidos(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fecha: String,
    val precio: Float,
    val cantidad: Int,
    val id_pizza: Int,
)
