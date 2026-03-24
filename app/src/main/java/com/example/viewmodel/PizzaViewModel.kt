package com.example.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pizza.Datos.Datos
import com.example.pizza.Datos.Pizza
import com.example.pizza.Datos.PizzaDAO
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PizzaViewModel (private val pizzaDAO: PizzaDAO): ViewModel(){
    //private val _pizza = mutableStateOf(value = Datos().loadPizza())

    private val _carrito = mutableStateMapOf<Int, Int>()

    init {
        viewModelScope.launch {
            val conteo = pizzaDAO.getCount()

            if (conteo == 0) {
            val pizzasAInsertar = Datos().loadPizza()
            pizzasAInsertar.forEach { pizza -> pizzaDAO.insert(pizza)
            }
        }
        }
    }
    val pizzaList = pizzaDAO.getAllpizzas().stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = emptyList()
    )
    fun obtenerCantidad(pizzaID: Int): Int = _carrito[pizzaID]?: 0

    fun agregarAlCarrito(pizzaId: Int){
        val actual = _carrito[pizzaId]?: 0
        _carrito[pizzaId] = actual + 1
    }
    fun Restar(pizzaId: Int){
        val actual = _carrito[pizzaId]?: 0
        _carrito[pizzaId] = maxOf(0, actual - 1)
    }

    //val pizzaList: State<List<pizza>> = _pizza
    fun actualizarpizza(pizzaEditada: Pizza) {
        viewModelScope.launch {
            pizzaDAO.update(pizzaEditada)
        }
    }
    fun getPizzaById(id: Int): Pizza?{
        return pizzaList.value.find { it.id == id}
    }
}