package com.example.sensores2;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewSensores;
    private Button btnActualizar;
    private SensorManager gestorSensores;
    private SensorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewSensores = findViewById(R.id.recyclerView);
        btnActualizar = findViewById(R.id.button);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        recyclerViewSensores.setLayoutManager(new GridLayoutManager(this, 2));

        adapter = new SensorAdapter(new ArrayList<>());
        recyclerViewSensores.setAdapter(adapter);

        CargarSensores();

        btnActualizar.setOnClickListener(v -> CargarSensores());
    }

    private void CargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        Log.d("Sensor", "Número total de sensores: " + lista.size());

        adapter.actualizarSensores(lista);
    }
}
