
package com.example.healthmate;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class StatisticsActivity extends AppCompatActivity {

    TextView tvTotalRecords;
    TextView tvLatestHeart;
    TextView tvLatestBP;
    TextView tvLatestWeight;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_statistics);

        tvTotalRecords = findViewById(R.id.tvTotalRecords);
        tvLatestHeart = findViewById(R.id.tvLatestHeart);
        tvLatestBP = findViewById(R.id.tvLatestBP);
        tvLatestWeight = findViewById(R.id.tvLatestWeight);

        databaseHelper = new DatabaseHelper(this);

        loadStatistics();
    }

    private void loadStatistics() {

        ArrayList<HealthRecord> list =
                databaseHelper.getAllHealthRecords();

        tvTotalRecords.setText(
                String.valueOf(list.size()));

        if (list.isEmpty()) {

            tvLatestHeart.setText("-- BPM");
            tvLatestBP.setText("-- / --");
            tvLatestWeight.setText("-- kg");

        } else {

            HealthRecord latest = list.get(0);

            tvLatestHeart.setText(
                    latest.getHeartRate() + " BPM");

            tvLatestBP.setText(
                    latest.getBloodPressure());

            tvLatestWeight.setText(
                    latest.getWeight() + " kg");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (databaseHelper != null) {
            loadStatistics();
        }
    }
}
