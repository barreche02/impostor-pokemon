package com.example.proyecto_pokemon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PersonajeAdapter
        extends RecyclerView.Adapter<PersonajeAdapter.PersonajeViewHolder> {

    private List<Personaje> listaPersonajes;
    private OnPersonajeClickListener listener;

    // Guarda la posición del personaje seleccionado
    private int personajeSeleccionado = -1;

    public interface OnPersonajeClickListener {
        void onPersonajeClick(Personaje personaje);
    }

    public PersonajeAdapter(
            List<Personaje> listaPersonajes,
            OnPersonajeClickListener listener) {

        this.listaPersonajes = listaPersonajes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PersonajeViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_personaje, parent, false);

        return new PersonajeViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull PersonajeViewHolder holder,
            int position) {

        Personaje personaje = listaPersonajes.get(position);

        // Mostrar nombre
        holder.txtNombre.setText(
                personaje.getNombre()
        );

        // Mostrar imagen
        holder.imgPersonaje.setImageResource(
                personaje.getImagen()
        );

        // Detectar si está seleccionado
        if (position == personajeSeleccionado) {
            holder.itemView.setAlpha(1.0f);
        } else {
            holder.itemView.setAlpha(0.6f);
        }

        // Detectar el clic
        holder.itemView.setOnClickListener(v -> {

            // Guardamos el personaje seleccionado
            personajeSeleccionado = holder.getAdapterPosition();

            // Actualizamos la pantalla
            notifyDataSetChanged();

            // Enviamos el personaje a MainActivity
            listener.onPersonajeClick(personaje);
        });
    }

    @Override
    public int getItemCount() {
        return listaPersonajes.size();
    }

    public static class PersonajeViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgPersonaje;
        TextView txtNombre;

        public PersonajeViewHolder(
                @NonNull View itemView) {

            super(itemView);

            imgPersonaje =
                    itemView.findViewById(R.id.imgPersonaje);

            txtNombre =
                    itemView.findViewById(R.id.txtNombre);
        }
    }
}