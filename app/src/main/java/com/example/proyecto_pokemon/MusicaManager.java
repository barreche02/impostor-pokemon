package com.example.proyecto_pokemon;

import android.content.Context;
import android.media.MediaPlayer;

/**
 * Reproduce la música de fondo de la app.
 * Es un único reproductor compartido: si dos pantallas usan la misma pista
 * (inicio de sesión y crear cuenta), la música sigue sin empezar de nuevo.
 *
 * Música: "ENLS's Pre-Looped Music Library" (https://www.enls.eu/prelooped/)
 */
public final class MusicaManager {

    private static final float VOLUMEN = 0.5f;

    private static MediaPlayer reproductor;
    private static int pistaActual = 0;

    private MusicaManager() {}

    /** Llamar desde onResume(): reproduce la pista o la reanuda si ya era la actual. */
    public static void reproducir(Context context, int pistaRes) {
        if (reproductor != null && pistaActual == pistaRes) {
            if (!reproductor.isPlaying()) reproductor.start();
            return;
        }
        liberar();
        reproductor = MediaPlayer.create(context.getApplicationContext(), pistaRes);
        if (reproductor == null) return;
        pistaActual = pistaRes;
        reproductor.setLooping(true);
        reproductor.setVolume(VOLUMEN, VOLUMEN);
        reproductor.start();
    }

    /** Llamar desde onPause(): pausa la música (p. ej. al salir de la app). */
    public static void pausar() {
        if (reproductor != null && reproductor.isPlaying()) reproductor.pause();
    }

    public static void liberar() {
        if (reproductor != null) {
            reproductor.release();
            reproductor = null;
            pistaActual = 0;
        }
    }
}
