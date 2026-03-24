package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pizza.Datos.PizzaDAO

//1. Heredamos de ViewModelProvider.Factory
class pizzaViewModelFactory(private val dao: PizzaDAO) : ViewModelProvider.Factory {

    // 2. función que Android llama cuando necesita el ViewModel
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PizzaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PizzaViewModel(dao) as T
        }
        throw IllegalArgumentException("No se pudo crear este ViewModel")
    }
}