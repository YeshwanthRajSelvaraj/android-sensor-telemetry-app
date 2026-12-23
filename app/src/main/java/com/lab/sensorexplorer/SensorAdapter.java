package com.lab.sensorexplorer;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;


public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.ViewHolder> {
    private final List<Sensor> sensorList;

    public SensorAdapter(List<Sensor> sensorList) {
        this.sensorList = sensorList;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sensor, parent, false);
        return new ViewHolder(v);
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Sensor s = this.sensorList.get(position);
        holder.tvName.setText(s.getName());
        holder.tvType.setText(s.getStringType());
        holder.tvVendor.setText("Vendor: " + s.getVendor() + " (v" + s.getVersion() + ")");
        holder.tvPower.setText(String.format(Locale.getDefault(), "Power: %.2f mA | Max: %.1f", Float.valueOf(s.getPower()), Float.valueOf(s.getMaximumRange())));
    }

    public int getItemCount() {
        return this.sensorList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        TextView tvPower;
        TextView tvType;
        TextView tvVendor;

        ViewHolder(View itemView) {
            super(itemView);
            this.tvName = (TextView) itemView.findViewById(R.id.tvSensorName);
            this.tvType = (TextView) itemView.findViewById(R.id.tvSensorType);
            this.tvVendor = (TextView) itemView.findViewById(R.id.tvSensorVendor);
            this.tvPower = (TextView) itemView.findViewById(R.id.tvSensorPower);
        }
    }
}
