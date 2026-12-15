
package com.example.healthmate;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.text.TextUtils;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddHealthActivity extends AppCompatActivity {

    EditText etHeartRate, etBloodPressure, etWeight;
    Button btnSaveHealth;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_health);

        etHeartRate = findViewById(R.id.etHeartRate);
        etBloodPressure = findViewById(R.id.etBloodPressure);
        etWeight = findViewById(R.id.etWeight);
        btnSaveHealth = findViewById(R.id.btnSaveHealth);

        databaseHelper = new DatabaseHelper(this);

        btnSaveHealth.setOnClickListener(v -> saveHealthRecord());
    }

    private void saveHealthRecord() {

        String heartRate = etHeartRate.getText().toString().trim();
        String bloodPressure = etBloodPressure.getText().toString().trim();
        String weight = etWeight.getText().toString().trim();

        if (TextUtils.isEmpty(heartRate) ||
                TextUtils.isEmpty(bloodPressure) ||
                TextUtils.isEmpty(weight)) {

            Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String date = new SimpleDateFormat(
                "dd-MM-yyyy", Locale.getDefault()
        ).format(new Date());

        boolean inserted = databaseHelper.insertHealthRecord(
                heartRate, bloodPressure, weight, date
        );

        if (inserted) {

            Toast.makeText(this,
                    "Health Record Saved Successfully!",
                    Toast.LENGTH_SHORT).show();

            finish();

        } else {

            Toast.makeText(this,
                    "Failed to save record",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
