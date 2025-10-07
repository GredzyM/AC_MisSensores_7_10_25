package com.example.sensores2;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorViewHolder> {

    private List<Sensor> listaSensores;

    public SensorAdapter(List<Sensor> listaSensores) {
        this.listaSensores = listaSensores;
    }

    @Override
    public SensorViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sensor_item, parent, false);
        return new SensorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SensorViewHolder holder, int position) {
        Sensor sensor = listaSensores.get(position);

        String name = sensor.getName();
        String vendor = sensor.getVendor();
        String version = String.valueOf(sensor.getVersion());
        String resolution = String.valueOf(sensor.getResolution());

        if (name != null && !name.isEmpty()) {
            holder.txtName.setText(name);
        } else {
            holder.txtName.setText("Nombre no disponible");
        }

        if (vendor != null && !vendor.isEmpty()) {
            holder.txtVendor.setText(vendor);
        } else {
            holder.txtVendor.setText("Fabricante no disponible");
        }

        if (version != null && !version.isEmpty()) {
            holder.txtVersion.setText(version);
        } else {
            holder.txtVersion.setText("Versión no disponible");
        }

        if (resolution != null && !resolution.isEmpty()) {
            holder.txtResolution.setText(resolution);
        } else {
            holder.txtResolution.setText("Resolución no disponible");
        }
    }

    @Override
    public int getItemCount() {
        return listaSensores.size();
    }

    public void actualizarSensores(List<Sensor> nuevosSensores) {
        listaSensores.clear();
        listaSensores.addAll(nuevosSensores);
        notifyDataSetChanged();
    }

    static class SensorViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtVendor, txtVersion, txtResolution;
        MaterialCardView cardView;

        public SensorViewHolder(View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            txtName = itemView.findViewById(R.id.txtName);
            txtVendor = itemView.findViewById(R.id.txtVendor);
            txtVersion = itemView.findViewById(R.id.txtVersion);
            txtResolution = itemView.findViewById(R.id.txtResolution);
        }
    }
}
