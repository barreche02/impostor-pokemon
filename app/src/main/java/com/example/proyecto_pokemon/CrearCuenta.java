package com.example.proyecto_pokemon;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CrearCuenta extends AppCompatActivity {

    private static final int LONGITUD_MINIMA_PASSWORD = 6;

    private EditText etUsuario;
    private EditText etPassword;
    private EditText etConfirmarPassword;
    private TextView tvError;
    private Button btnCrear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.crear_cuenta);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        etConfirmarPassword = findViewById(R.id.etConfirmarPassword);
        tvError = findViewById(R.id.tvError);
        btnCrear = findViewById(R.id.btnCrearCuenta);

        btnCrear.setOnClickListener(v -> intentarCrearCuenta());
    }

    private void intentarCrearCuenta() {
        String usuario = etUsuario.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirmar = etConfirmarPassword.getText().toString();

        if (TextUtils.isEmpty(usuario) || TextUtils.isEmpty(password)) {
            mostrarError(getString(R.string.error_campos_vacios));
            return;
        }
        if (!FirebaseHelper.esUsuarioValido(usuario)) {
            mostrarError(getString(R.string.error_usuario_invalido));
            return;
        }
        if (password.length() < LONGITUD_MINIMA_PASSWORD) {
            mostrarError(getString(R.string.error_password_corta, LONGITUD_MINIMA_PASSWORD));
            return;
        }
        if (!password.equals(confirmar)) {
            mostrarError(getString(R.string.error_password_no_coincide));
            return;
        }

        btnCrear.setEnabled(false);

        FirebaseAuth auth = FirebaseHelper.auth();
        auth.createUserWithEmailAndPassword(FirebaseHelper.usuarioAEmail(usuario), password)
                .addOnSuccessListener(resultado -> {
                    String uid = resultado.getUser().getUid();
                    FirebaseHelper.refUsuario(uid)
                            .setValue(new Usuario(usuario))
                            .addOnCompleteListener(tarea -> {
                                // Al crear la cuenta Firebase inicia sesión solo;
                                // cerramos para que el jugador entre desde la pantalla de login.
                                auth.signOut();
                                if (isFinishing() || isDestroyed()) return;
                                if (tarea.isSuccessful()) {
                                    Toast.makeText(this, R.string.cuenta_creada, Toast.LENGTH_SHORT).show();
                                    finish();
                                } else {
                                    btnCrear.setEnabled(true);
                                    mostrarError(getString(FirebaseHelper.mensajeError(tarea.getException())));
                                }
                            });
                })
                .addOnFailureListener(e -> {
                    if (isFinishing() || isDestroyed()) return;
                    btnCrear.setEnabled(true);
                    mostrarError(getString(FirebaseHelper.mensajeError(e)));
                });
    }

    private void mostrarError(String mensaje) {
        tvError.setText(mensaje);
        tvError.setVisibility(TextView.VISIBLE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        MusicaManager.reproducir(this, R.raw.musica_login);
    }

    @Override
    protected void onPause() {
        super.onPause();
        MusicaManager.pausar();
    }
}
