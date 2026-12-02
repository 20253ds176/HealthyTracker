package com.example.healthytracker.security;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.util.Base64;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/example/healthytracker/security/Cifrado;", "", "()V", "ALIAS", "", "cifrar", "texto", "descifrar", "obtenerClave", "Ljavax/crypto/SecretKey;", "app_debug"})
public final class Cifrado {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ALIAS = "HealthyTrackerKey";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.healthytracker.security.Cifrado INSTANCE = null;
    
    private Cifrado() {
        super();
    }
    
    private final javax.crypto.SecretKey obtenerClave() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String cifrar(@org.jetbrains.annotations.NotNull()
    java.lang.String texto) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String descifrar(@org.jetbrains.annotations.NotNull()
    java.lang.String texto) {
        return null;
    }
}