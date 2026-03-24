package com.example.pizza.ui.navigation

sealed class Screens (val route: String) {
    data object Login: Screens(route = "loginscreen")
    data object carrito: Screens(route = "carrito")
    data object  PizzaList : Screens(route = "pizzas")
    data object  PizzaEdit : Screens("pizza_editar/{pizzaId}"){
        fun  createRoute(pizzaId: Int) = "pizza_editar/$pizzaId"
    }
}