package com.rodrigo.eventhub;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class EventoAdapter extends RecyclerView.Adapter<EventoAdapter.EventoViewHolder> {

    private final List<Evento> listaEventos;

    public EventoAdapter(List<Evento> listaEventos) {
        this.listaEventos = listaEventos;
    }

    @NonNull
    @Override
    public EventoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_evento, parent, false);
        return new EventoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventoViewHolder holder, int position) {
        Evento evento = listaEventos.get(position);

        holder.txtNome.setText(evento.getNome());
        holder.txtLocal.setText(evento.getLocal());
        holder.txtDataHorario.setText(evento.getDataHorario());

        holder.btnExcluir.setOnClickListener(v ->
                FirebaseDatabase.getInstance()
                        .getReference("eventos")
                        .child(evento.getId())
                        .removeValue()
                        .addOnSuccessListener(unused ->
                                Toast.makeText(v.getContext(), "Evento excluído!", Toast.LENGTH_SHORT).show())
        );
    }

    @Override
    public int getItemCount() {
        return listaEventos.size();
    }

    public static class EventoViewHolder extends RecyclerView.ViewHolder {

        TextView txtNome;
        TextView txtLocal;
        TextView txtDataHorario;
        Button btnExcluir;

        public EventoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNome = itemView.findViewById(R.id.txtNome);
            txtLocal = itemView.findViewById(R.id.txtLocal);
            txtDataHorario = itemView.findViewById(R.id.txtDataHorario);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }
}