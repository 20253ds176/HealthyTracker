package com.example.healthytracker.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0017"}, d2 = {"Lcom/example/healthytracker/data/HealthyDao;", "", "guardarHabitos", "", "habitos", "", "Lcom/example/healthytracker/data/Habito;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guardarRegistro", "registro", "Lcom/example/healthytracker/data/RegistroDiario;", "(Lcom/example/healthytracker/data/RegistroDiario;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guardarUsuario", "usuario", "Lcom/example/healthytracker/data/Usuario;", "(Lcom/example/healthytracker/data/Usuario;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerHabitos", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerRegistro", "fecha", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerUsuario", "app_debug"})
@androidx.room.Dao()
public abstract interface HealthyDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object guardarUsuario(@org.jetbrains.annotations.NotNull()
    com.example.healthytracker.data.Usuario usuario, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM usuarios LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerUsuario(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.healthytracker.data.Usuario> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object guardarHabitos(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.healthytracker.data.Habito> habitos, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM habitos")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerHabitos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.healthytracker.data.Habito>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object guardarRegistro(@org.jetbrains.annotations.NotNull()
    com.example.healthytracker.data.RegistroDiario registro, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM registros_diarios WHERE fecha = :fecha LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerRegistro(@org.jetbrains.annotations.NotNull()
    java.lang.String fecha, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.healthytracker.data.RegistroDiario> $completion);
}