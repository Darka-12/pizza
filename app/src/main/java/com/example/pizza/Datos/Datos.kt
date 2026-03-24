package com.example.pizza.Datos
import com.example.pizza.R
import com.example.pizza.Datos.Pizza


class Datos {
    fun loadPizza(): List<Pizza>{
        return listOf<Pizza>(
            Pizza(stringResourceId = R.string.Hawaiana, imageResorceld = R.drawable.hawaiana, cantidad = 8),
            Pizza(stringResourceId = R.string.Pepperoni, imageResorceld = R.drawable.pepperoni, cantidad = 3),
            Pizza(stringResourceId = R.string.Queso, imageResorceld = R.drawable.mozzarella, cantidad = 2),
            Pizza(stringResourceId = R.string.Mexicana, imageResorceld = R.drawable.mexicana, cantidad = 5),
            Pizza(stringResourceId = R.string.Cuentro_Estaciones, imageResorceld = R.drawable.cuatro_estaciones, cantidad = 5),
        )
    }
}