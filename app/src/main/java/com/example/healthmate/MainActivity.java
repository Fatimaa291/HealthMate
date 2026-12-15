package com.example.healthmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btnAddHealth, btnTracker, btnHistory, btnStatistics;

    TextView tvHeartRate, tvBloodPressure, tvWeight;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect dashboard TextViews
        tvHeartRate = findViewById(R.id.tvHeartRate);
        tvBloodPressure = findViewById(R.id.tvBloodPressure);
        tvWeight = findViewById(R.id.tvWeight);

        // Initialize Database
        databaseHelper = new DatabaseHelper(this);

        // Connect Buttons
        btnAddHealth = findViewById(R.id.btnAddHealth);
        btnTracker = findViewById(R.id.btnTracker);
        btnHistory = findViewById(R.id.btnHistory);
        btnStatistics = findViewById(R.id.btnStatistics);

        // Add Health
        btnAddHealth.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    AddHealthActivity.class);
            startActivity(intent);
        });

        // Activity Tracker
        btnTracker.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    ActivityTrackerActivity.class);
            startActivity(intent);
        });

        // Health History
        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    HistoryActivity.class);
            startActivity(intent);
        });

        // Statistics
        btnStatistics.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    StatisticsActivity.class);
            startActivity(intent);
        });
    }

    // Load latest health record
    private void loadDashboard() {

        ArrayList<HealthRecord> healthList =
                databaseHelper.getAllHealthRecords();

        if (healthList.isEmpty()) {

            tvHeartRate.setText("-- BPM");
            tvBloodPressure.setText("-- / -- mmHg");
            tvWeight.setText("-- kg");

        } else {

            HealthRecord latest = healthList.get(0);

            tvHeartRate.setText(
                    latest.getHeartRate() + " BPM"
            );

            tvBloodPressure.setText(
                    latest.getBloodPressure() + " mmHg"
            );

            tvWeight.setText(
                    latest.getWeight() + " kg"
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (databaseHelper != null) {
            loadDashboard();
        }
    }
}
