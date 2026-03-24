package com.example.pizza.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.pizza.ui.screens.Loginscreens
import com.example.pizza.ui.screens.PizzaApp
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.pizza.Datos.AppDatabase
import com.example.pizza.ui.screens.EditarPizza
import com.example.viewmodel.PizzaViewModel
import com.example.viewmodel.pizzaViewModelFactory

@OptIn (ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    //paso 1 crear el controlador de la navegacion
    val navController = rememberNavController()

    val contexto = LocalContext.current

    val db = AppDatabase.getInstance(contexto)

    val factory = pizzaViewModelFactory(db.pizzaDao())
    val pizzaViewModel: PizzaViewModel = viewModel(factory = factory)

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route


    Scaffold(
        // Definimos la barra de arriba despues del controller
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Pizza") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },

        ) { innerPadding ->
        // El contenido principal DEBE usar 'innerPadding'
        Box(modifier = Modifier.padding(innerPadding)) {

            //aqui va el contenido del NAVHOST
        }

        NavHost(
            navController = navController,
            startDestination = Screens.Login.route //Iremos a la pantalla login

        ) {
            //declarar la ruta de navegacion
            composable(route = Screens.Login.route) {
                Loginscreens(onLoginClick = {
                    navController.navigate(Screens.PizzaList.route)
                })
            }
            composable(route = Screens.carrito.route) {

            }
            composable (Screens.PizzaList.route){

                PizzaApp(
                  viewModel = pizzaViewModel,
                    onEditarClick = { id ->
                        navController.navigate("pizza_editar/$id")
                    }
                )
            }
            composable (Screens.PizzaEdit.route,
                arguments = listOf(navArgument("pizzaId"){type = NavType.IntType})
            )
            {backStateckEntry ->
                val pizzaId = backStateckEntry.arguments?.getInt("pizzaId") ?: 0
                val pizzaEditar = pizzaViewModel.getPizzaById(pizzaId)
                if(pizzaEditar != null){
                    EditarPizza(
                        pizza = pizzaEditar,
                        onEditarClick = {pizzaActualizada ->
                    pizzaViewModel.actualizarpizza(pizzaActualizada)
                    navController.popBackStack()
                        }
                    )
                }
            }


        }
    }
}

