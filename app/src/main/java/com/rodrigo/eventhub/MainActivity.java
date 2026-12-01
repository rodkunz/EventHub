package com.rodrigo.eventhub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    private EditText edtNome;
    private EditText edtLocal;
    private EditText edtDataHorario;
    private DatabaseReference eventosRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        eventosRef = FirebaseDatabase.getInstance().getReference("eventos");

        edtNome = findViewById(R.id.edtNome);
        edtLocal = findViewById(R.id.edtLocal);
        edtDataHorario = findViewById(R.id.edtDataHorario);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnListar = findViewById(R.id.btnListar);

        btnSalvar.setOnClickListener(view -> salvarEvento());

        btnListar.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, ListaActivity.class);
            startActivity(intent);
        });
    }

    private void salvarEvento() {
        String nome = edtNome.getText().toString().trim();
        String local = edtLocal.getText().toString().trim();
        String dataHorario = edtDataHorario.getText().toString().trim();

        if (nome.isEmpty() || local.isEmpty() || dataHorario.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("Atenção")
                    .setMessage("Preencha todos os campos antes de salvar.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        String id = eventosRef.push().getKey();
        Evento evento = new Evento(id, nome, local, dataHorario);

        eventosRef.child(id).setValue(evento)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Evento cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                    edtNome.setText("");
                    edtLocal.setText("");
                    edtDataHorario.setText("");
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Erro ao cadastrar evento.", Toast.LENGTH_SHORT).show());
    }
}