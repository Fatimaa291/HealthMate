
package com.example.healthmate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HealthAdapter extends RecyclerView.Adapter<HealthAdapter.HealthViewHolder> {

    private ArrayList<HealthRecord> healthList;

    public HealthAdapter(ArrayList<HealthRecord> healthList) {
        this.healthList = healthList;
    }

    @NonNull
    @Override
    public HealthViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_health_record, parent, false);

        return new HealthViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull HealthViewHolder holder, int position) {

        HealthRecord record = healthList.get(position);

        holder.tvDate.setText("Date: " + record.getDate());
        holder.tvHeart.setText("Heart Rate: " + record.getHeartRate() + " BPM");
        holder.tvBP.setText("Blood Pressure: " + record.getBloodPressure() + " mmHg");
        holder.tvWeight.setText("Weight: " + record.getWeight() + " kg");
    }

    @Override
    public int getItemCount() {
        return healthList.size();
    }

    public static class HealthViewHolder extends RecyclerView.ViewHolder {

        TextView tvDate, tvHeart, tvBP, tvWeight;

        public HealthViewHolder(@NonNull View itemView) {
            super(itemView);

            tvDate = itemView.findViewById(R.id.tvRecordDate);
            tvHeart = itemView.findViewById(R.id.tvRecordHeart);
            tvBP = itemView.findViewById(R.id.tvRecordBP);
            tvWeight = itemView.findViewById(R.id.tvRecordWeight);
        }
    }
}
