package com.example.proyecto_pokemon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SelectorPJ extends AppCompatActivity {

    private RecyclerView recyclerPersonajes;
    private PersonajeAdapter adapter;
    private List<Personaje> listaPersonajes;

    // Variable para guardar el Pokémon que el usuario elija
    private Personaje personajeSeleccionado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layaout_personajes);

        recyclerPersonajes = findViewById(R.id.recyclerPersonajes);
        Button btnConfirmar = findViewById(R.id.btnConfirmar);

        listaPersonajes = new ArrayList<>();

        // --- GENERACIÓN 1 ---
        listaPersonajes.add(new Personaje("Bulbasaur", R.drawable.bulbasaur));
        listaPersonajes.add(new Personaje("Charmander", R.drawable.charmander));
        listaPersonajes.add(new Personaje("Squirtle", R.drawable.squirtle));

        // --- GENERACIÓN 2 ---
        listaPersonajes.add(new Personaje("Chikorita", R.drawable.chikorita));
        listaPersonajes.add(new Personaje("Cyndaquil", R.drawable.cyndaquil));
        listaPersonajes.add(new Personaje("Totodile", R.drawable.totodile));

        // --- GENERACIÓN 3 ---
        listaPersonajes.add(new Personaje("Treecko", R.drawable.treecko));
        listaPersonajes.add(new Personaje("Torchic", R.drawable.torchic));
        listaPersonajes.add(new Personaje("Mudkip", R.drawable.mudkip));

        // --- GENERACIÓN 4 ---
        listaPersonajes.add(new Personaje("Turtwig", R.drawable.turtwig));
        listaPersonajes.add(new Personaje("Chimchar", R.drawable.chimchar));
        listaPersonajes.add(new Personaje("Piplup", R.drawable.piplup));

        // --- GENERACIÓN 5 ---
        listaPersonajes.add(new Personaje("Snivy", R.drawable.snivy));
        listaPersonajes.add(new Personaje("Tepig", R.drawable.tepig));
        listaPersonajes.add(new Personaje("Oshawott", R.drawable.oshawott));

        // --- GENERACIÓN 6 ---
        listaPersonajes.add(new Personaje("Chespin", R.drawable.chespin));
        listaPersonajes.add(new Personaje("Fennekin", R.drawable.fennekin));
        listaPersonajes.add(new Personaje("Froakie", R.drawable.froakie));

        // --- GENERACIÓN 7 ---
        listaPersonajes.add(new Personaje("Rowlet", R.drawable.rowlet));
        listaPersonajes.add(new Personaje("Litten", R.drawable.litten));
        listaPersonajes.add(new Personaje("Popplio", R.drawable.popplio));

        // --- GENERACIÓN 8 ---
        listaPersonajes.add(new Personaje("Grookey", R.drawable.grookey));
        listaPersonajes.add(new Personaje("Scorbunny", R.drawable.scorbunny));
        listaPersonajes.add(new Personaje("Sobble", R.drawable.sobble));

        // --- GENERACIÓN 9 ---
        listaPersonajes.add(new Personaje("Sprigatito", R.drawable.sprigatito));
        listaPersonajes.add(new Personaje("Fuecoco", R.drawable.fuecoco));
        listaPersonajes.add(new Personaje("Quaxly", R.drawable.quaxly));

        // --- EXTRAS ---
        listaPersonajes.add(new Personaje("Pikachu", R.drawable.pikachu));
        listaPersonajes.add(new Personaje("Eevee", R.drawable.eevee));
        listaPersonajes.add(new Personaje("Riolu", R.drawable.riolu));

        // Inicializamos el adaptador una sola vez y guardamos la selección
        adapter = new PersonajeAdapter(listaPersonajes, personaje -> {
            personajeSeleccionado = personaje;
        });

        recyclerPersonajes.setAdapter(adapter);
        recyclerPersonajes.setLayoutManager(new GridLayoutManager(this, 3));

        // Programar el botón de confirmar
        btnConfirmar.setOnClickListener(v -> {
            if (personajeSeleccionado != null) {
                // Cambiar a la siguiente Activity (por ejemplo, MainActivity)
                Intent intent = new Intent(SelectorPJ.this, MainActivity.class);
                intent.putExtra("nombre_pokemon", personajeSeleccionado.getNombre());
                intent.putExtra("imagen_pokemon", personajeSeleccionado.getImagen());
                startActivity(intent);
                finish(); // Cierra el selector para que no se pueda volver atrás con el botón de móvil
            } else {
                Toast.makeText(SelectorPJ.this, "Por favor, selecciona un Pokémon primero", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        MusicaManager.reproducir(this, R.raw.musica_selector);
    }

    @Override
    protected void onPause() {
        super.onPause();
        MusicaManager.pausar();
    }
}
