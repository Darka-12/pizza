package com.example.pizza.Datos

import com.example.pizza.R
import com.example.pizza.Modelo.pizza

class Datos {
    fun loadPizza(): List<pizza>{
        return listOf<pizza>(
            pizza(R.string.Hawaiana,imageResorceld = R.drawable.hawaiana),
            pizza(R.string.Pepperoni, imageResorceld = R.drawable.pepperoni),
            pizza(R.string.Queso, imageResorceld = R.drawable.mozzarella),
            pizza(R.string.Mexicana, imageResorceld = R.drawable.mexicana),
            pizza(R.string.Cuentro_Estaciones, imageResorceld = R.drawable.cuatro_estaciones),
        )
    }
}