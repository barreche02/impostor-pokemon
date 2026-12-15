package com.example.proyecto_pokemon;

import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Utilidades compartidas para Firebase.
 *
 * El jugador solo escribe un nombre de usuario, pero Firebase Authentication
 * necesita un correo: por dentro "ash" se convierte en "ash@proyectopokemon.app".
 * Ese correo no existe ni recibe mensajes; solo sirve de identificador.
 */
public final class FirebaseHelper {

    private static final String DOMINIO_USUARIOS = "@proyectopokemon.app";
    private static final Pattern USUARIO_VALIDO = Pattern.compile("[A-Za-z0-9._-]{3,20}");

    private FirebaseHelper() {
    }

    public static FirebaseAuth auth() {
        return FirebaseAuth.getInstance();
    }

    /** Nodo usuarios/{uid} de la Realtime Database. */
    public static DatabaseReference refUsuario(String uid) {
        return FirebaseDatabase.getInstance().getReference("usuarios").child(uid);
    }

    public static boolean esUsuarioValido(String usuario) {
        return USUARIO_VALIDO.matcher(usuario).matches();
    }

    public static String usuarioAEmail(String usuario) {
        return usuario.toLowerCase(Locale.ROOT) + DOMINIO_USUARIOS;
    }

    /** Traduce los errores de Firebase a un mensaje para el jugador. */
    public static int mensajeError(Exception e) {
        if (e instanceof FirebaseNetworkException) return R.string.error_conexion;
        if (e instanceof FirebaseAuthUserCollisionException) return R.string.error_usuario_existe;
        if (e instanceof FirebaseAuthInvalidUserException
                || e instanceof FirebaseAuthInvalidCredentialsException) {
            return R.string.error_credenciales;
        }
        return R.string.error_desconocido;
    }
}
