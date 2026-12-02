package com.example.healthytracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface HealthyDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarUsuario(usuario: Usuario)

    @Query("SELECT * FROM usuarios LIMIT 1")
    suspend fun obtenerUsuario(): Usuario?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun guardarHabitos(habitos: List<Habito>)

    @Query("SELECT * FROM habitos")
    suspend fun obtenerHabitos(): List<Habito>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarRegistro(registro: RegistroDiario)

    @Query("SELECT * FROM registros_diarios WHERE fecha = :fecha LIMIT 1")
    suspend fun obtenerRegistro(fecha: String): RegistroDiario?
}
