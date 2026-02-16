package com.example.pizza.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.pizza.ui.screens.Loginscreens
import com.example.pizza.ui.screens.PizzaApp
import androidx.navigation.compose.composable

@Composable
fun AppNavigation(){
    //paso 1 crear el controlador de la navegacion
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login" //Iremos a la pantalla login

    ){
        //declarar la ruta de navegacion
        composable(route = "login"){
            Loginscreens (onLoginClick = {
                navController.navigate(route = "pizza")
            })
        }
        composable(route = "pizza"){
            PizzaApp()
        }
    }
}

