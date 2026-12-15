
package com.example.healthmate;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityTrackerActivity extends AppCompatActivity {

    EditText etSteps, etDistance;

    Button btnCalculate;

    TextView tvStepsResult;
    TextView tvDistanceResult;
    TextView tvCaloriesResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_tracker);

        etSteps = findViewById(R.id.etSteps);
        etDistance = findViewById(R.id.etDistance);

        btnCalculate = findViewById(R.id.btnCalculate);

        tvStepsResult = findViewById(R.id.tvStepsResult);
        tvDistanceResult = findViewById(R.id.tvDistanceResult);
        tvCaloriesResult = findViewById(R.id.tvCaloriesResult);

        btnCalculate.setOnClickListener(v -> calculateActivity());
    }

    private void calculateActivity() {

        String stepsText = etSteps.getText().toString().trim();
        String distanceText = etDistance.getText().toString().trim();

        if (stepsText.isEmpty() || distanceText.isEmpty()) {

            Toast.makeText(this,
                    "Please enter steps and distance",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        try {

            int steps = Integer.parseInt(stepsText);
            double distance = Double.parseDouble(distanceText);

            if (steps < 0 || distance < 0 ||
                    !Double.isFinite(distance)) {

                Toast.makeText(this,
                        "Please enter valid positive values",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            // Rough estimate only; actual calories vary by person.
            double calories = distance * 50;

            tvStepsResult.setText("Steps: " + steps);

            tvDistanceResult.setText(
                    String.format(java.util.Locale.getDefault(),
                            "Distance: %.2f km", distance));

            tvCaloriesResult.setText(
                    String.format(java.util.Locale.getDefault(),
                            "Estimated Calories: %.0f kcal", calories));

        } catch (NumberFormatException e) {

            Toast.makeText(this,
                    "Please enter valid numbers",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
