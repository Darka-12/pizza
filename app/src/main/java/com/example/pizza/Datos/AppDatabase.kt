package com.example.pizza.Datos

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Pizza::class, Pedidos::class],
    version = 1,
    exportSchema = false)
abstract class AppDatabase : RoomDatabase(){
    //conectar DAOS
    abstract fun pizzaDao(): PizzaDAO
    abstract fun pedidosDao(): PedidosDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null


        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "pizza_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}