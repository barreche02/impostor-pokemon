package com.example.proyecto_pokemon;

/**
 * Datos del jugador guardados en Realtime Database, en usuarios/{uid}.
 * La contraseña NO se guarda aquí: la gestiona Firebase Authentication.
 * Firebase necesita el constructor vacío y los campos públicos para leer/escribir.
 */
public class Usuario {

    public String usuario;

    public Usuario() {
    }

    public Usuario(String usuario) {
        this.usuario = usuario;
    }
}
