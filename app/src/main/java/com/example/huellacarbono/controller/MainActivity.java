package com.example.huellacarbono.controller;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.huellacarbono.R;
import com.example.huellacarbono.model.ActividadCarbono;
import com.example.huellacarbono.model.ActividadCarbonoDao;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner spTipo;
    EditText edtCantidad, edtFecha;
    Button btnGuardar, btnRefrescar;
    TextView txtResultado;
    ListView listActividades;

    ActividadCarbonoDao dao;
    ArrayAdapter<ActividadCarbono> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spTipo = findViewById(R.id.spTipo);
        edtCantidad = findViewById(R.id.edtCantidad);
        edtFecha = findViewById(R.id.edtFecha);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnRefrescar = findViewById(R.id.btnRefrescar);
        txtResultado = findViewById(R.id.txtResultado);
        listActividades = findViewById(R.id.listActividades);

        dao = new ActividadCarbonoDao(this);

        ArrayAdapter<CharSequence> spinnerAdapter =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.tipos_actividad,
                        android.R.layout.simple_spinner_item
                );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTipo.setAdapter(spinnerAdapter);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                new ArrayList<>()
        );
        listActividades.setAdapter(adapter);

        btnGuardar.setOnClickListener(v -> guardarActividad());
        btnRefrescar.setOnClickListener(v -> cargarDatos());

        cargarDatos();
    }

    private void guardarActividad() {

        if (edtCantidad.getText().toString().isEmpty()
                || edtFecha.getText().toString().isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String tipo = spTipo.getSelectedItem().toString();
        double cantidad = Double.parseDouble(edtCantidad.getText().toString());
        String fecha = edtFecha.getText().toString();

        ActividadCarbono actividad = new ActividadCarbono(tipo, cantidad, fecha);
        dao.insertar(actividad);

        Toast.makeText(this, "Actividad registrada", Toast.LENGTH_SHORT).show();

        edtCantidad.setText("");
        edtFecha.setText("");

        cargarDatos();
    }

    private void cargarDatos() {

        adapter.clear();
        adapter.addAll(dao.listar());
        adapter.notifyDataSetChanged();

        double total = dao.obtenerHuellaTotal();
        txtResultado.setText("Huella total: " + total + " kg CO₂");
    }
}
