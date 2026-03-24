package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.pizza.Datos.PizzaDAO

class PizzaDAOViewModel(private val pizzaDao: PizzaDAO): ViewModel(){
    val todasPizzas = pizzaDao.getAllpizzas()
}