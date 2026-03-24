package com.example.pizza.Datos

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.room.Entity
import androidx.room.PrimaryKey

//definir tabla
@Entity("Pizzas")
data class Pizza(
    @PrimaryKey(autoGenerate = true) val id: Int =  0,
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResorceld: Int,
    val cantidad: Int,
)
