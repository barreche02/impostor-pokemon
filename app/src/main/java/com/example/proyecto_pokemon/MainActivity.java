package com.example.proyecto_pokemon;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etUsuario;
    private EditText etPassword;
    private TextView tvError;
    private Button btnLogin;
    private CheckBox cbTerminos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        tvError = findViewById(R.id.tvError);
        btnLogin = findViewById(R.id.btnIniciarSesion);
        cbTerminos = findViewById(R.id.cbTerminos);
        findViewById(R.id.tvEnlaceTerminos).setOnClickListener(v -> mostrarTerminos());
        Button btnCrearCuenta = findViewById(R.id.btnCrearCuenta);

        btnCrearCuenta.setOnClickListener(v ->
                startActivity(new Intent(this, CrearCuenta.class)));
        btnLogin.setOnClickListener(v -> intentarLogin());
    }

    private void intentarLogin() {
        String usuario = etUsuario.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (TextUtils.isEmpty(usuario) || TextUtils.isEmpty(password)) {
            mostrarError(getString(R.string.error_campos_vacios));
            return;
        }

        if (!cbTerminos.isChecked()) {
            mostrarError(getString(R.string.error_terminos));
            return;
        }

        btnLogin.setEnabled(false);
        FirebaseHelper.auth()
                .signInWithEmailAndPassword(FirebaseHelper.usuarioAEmail(usuario), password)
                .addOnSuccessListener(resultado -> {
                    if (isFinishing() || isDestroyed()) return;
                    entrar(resultado.getUser().getUid());
                })
                .addOnFailureListener(this::fallarLogin);
    }

    private void entrar(String uid) {
        tvError.setVisibility(TextView.GONE);
        Intent intent = new Intent(MainActivity.this, SelectorPJ.class);
        intent.putExtra("USUARIO_ID", uid);
        startActivity(intent);
        finish();

        Toast.makeText(this, R.string.login_correcto, Toast.LENGTH_SHORT).show();
    }

    private void fallarLogin(Exception e) {
        if (isFinishing() || isDestroyed()) return;
        btnLogin.setEnabled(true);
        mostrarError(getString(FirebaseHelper.mensajeError(e)));
    }

    private void mostrarTerminos() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.titulo_terminos)
                .setMessage(R.string.texto_terminos)
                .setPositiveButton(R.string.cerrar, null)
                .show();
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
