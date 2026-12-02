package com.example.healthytracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey val id: Int = 1,
    val nombre: String
)

@Entity(tableName = "habitos")
data class Habito(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val unidad: String,
    val objetivo: Int
)

// En la base de datos se guarda un solo texto cifrado con todos los valores del día.
@Entity(tableName = "registros_diarios")
data class RegistroDiario(
    @PrimaryKey val fecha: String,
    val datosCifrados: String
)

// Modelo que utiliza la pantalla mientras la aplicación está abierta.
data class DatosDiarios(
    val fecha: String,
    val aguaMl: Int = 0,
    val ejercicioMin: Int = 0,
    val descansoHoras: Int = 0,
    val comidas: Int = 0,
    val pasos: Int = 0
)
