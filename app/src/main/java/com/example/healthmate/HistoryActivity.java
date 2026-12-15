
package com.example.healthmate;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    RecyclerView recyclerHealthHistory;
    DatabaseHelper databaseHelper;
    HealthAdapter healthAdapter;
    ArrayList<HealthRecord> healthList;
    TextView tvEmptyHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_history);

        recyclerHealthHistory = findViewById(
                R.id.recyclerHealthHistory);

        databaseHelper = new DatabaseHelper(this);

        recyclerHealthHistory.setLayoutManager(
                new LinearLayoutManager(this));

        loadHealthRecords();
    }

    private void loadHealthRecords() {

        healthList = databaseHelper.getAllHealthRecords();

        healthAdapter = new HealthAdapter(healthList);

        recyclerHealthHistory.setAdapter(healthAdapter);

    }

    @Override
    protected void onResume() {
        super.onResume();

        if (databaseHelper != null &&
                recyclerHealthHistory != null) {
            loadHealthRecords();
        }
    }
}
