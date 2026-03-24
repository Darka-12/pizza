package com.example.pizza.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pizza.Datos.Datos
import com.example.pizza.Datos.Pizza
import com.example.viewmodel.PizzaViewModel

@Composable
fun PizzaApp(
    viewModel: PizzaViewModel = viewModel(), onEditarClick: (Int) -> Unit,
){
    val pizzaList by viewModel.pizzaList.collectAsState(initial = emptyList())
    ListaDePizzas(
        pizzaList = pizzaList, viewModel, onEditarClick
    )

}

@Composable
fun PizzaCard(pizza: Pizza,cant: Int,
              onAgregarClick: () -> Unit,
              onRestarClick: () -> Unit,
              onEditarClick: (Int) -> Unit,
              modifier: Modifier= Modifier) {

    Card(modifier,
        colors = CardDefaults.cardColors(
            contentColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column{
            Image(
                painter = painterResource(pizza.imageResorceld),
                contentDescription = stringResource(pizza.stringResourceId),
                modifier = modifier.fillMaxWidth().height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = LocalContext.current.getString(pizza.stringResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Row {
                Button(onClick = { onAgregarClick()}, enabled = cant<pizza.cantidad) { Text("+") }
                Text(
                    modifier = modifier,
                    text = "$cant",
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer

                )
                Button(onClick = { onRestarClick() }) { Text("-") }
                Button(onClick = { }) { Text("carrito") }
                IconButton(onClick = {onEditarClick(pizza.id)}) {
                    Icon(Icons.Default.Edit, contentDescription = "editar pizza") }
            }
            @Composable
            fun ExtendedButton(
                onClick: () -> Unit,
                modifier: Modifier = Modifier,
                content: @Composable RowScope.() -> Unit
            ) {
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        /* Other colors use values from MaterialTheme */
                    ),
                    onClick = onClick,
                    modifier = modifier,
                    content = content
                )
            }

        }
    }
}
/*
@Preview
@Composable
private fun GreetingPreview() {
    PizzaApp()

}*/
@Composable
fun ListaDePizzas(pizzaList: List<Pizza>, viewModel: PizzaViewModel, onEditarClick: (Int) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(pizzaList) { pizza ->
            PizzaCard(
                pizza = pizza,
                cant = viewModel.obtenerCantidad(pizza.stringResourceId),
                onAgregarClick = {viewModel.agregarAlCarrito(pizza.stringResourceId)},
                onRestarClick = {viewModel.Restar(pizza.stringResourceId)},
                modifier = Modifier.padding(8.dp),
                onEditarClick = onEditarClick

            )
        }
    }
}