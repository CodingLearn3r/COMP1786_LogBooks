package com.example.comp1786_logbook1_gcs240217;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Linking Views
        EditText etHeight = findViewById(R.id.etHeight);
        EditText etWeight = findViewById(R.id.etWeight);
        TextView tvBMI = findViewById(R.id.tvBMI);
        Button btnBMI = findViewById(R.id.btnBMI);
        Spinner spUOM = findViewById(R.id.spUOM);
        TextView tvHeightUOM = findViewById(R.id.tvHeightUOM);
        TextView tvWeightUOM = findViewById(R.id.tvWeightUOM);


        //Spinner
        // Create an ArrayAdapter using the string array and a default spinner layout.
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.spUOM,
                android.R.layout.simple_spinner_item
        );
        // Specify the layout to use when the list of choices appears.
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Apply the adapter to the spinner.
        spUOM.setAdapter(adapter);

        spUOM.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    tvHeightUOM.setText("m");
                    tvWeightUOM.setText("kg");
                    etHeight.setHint(R.string.etHeightHintMetric);
                    etWeight.setHint(R.string.etWeightHintMetric);
                } else {
                    tvHeightUOM.setText("in");
                    tvWeightUOM.setText("lb");
                    etHeight.setHint(R.string.etHeightHintImperial);
                    etWeight.setHint(R.string.etWeightHintImperial);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        //Validate data on button click + Calculate BMI
        btnBMI.setOnClickListener(v -> {
            String heightStr = etHeight.getText().toString().trim();
            String weightStr = etWeight.getText().toString().trim();

            // Validate that inputs are not empty
            if (heightStr.isEmpty() || weightStr.isEmpty()) {
                Toast.makeText(this, "Please enter both height and weight", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double height = Double.parseDouble(heightStr);
                double weight = Double.parseDouble(weightStr);

                if (height <= 0 || weight <= 0) {
                    Toast.makeText(this, "Values must be greater than 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                // Handle invalid input
                else if ((spUOM.getSelectedItemPosition() == 0 && (height > 3 || weight > 300) )
                        || (spUOM.getSelectedItemPosition() == 1 && (height > 118 || weight > 661))) {
                    Toast.makeText(this, "Invalid input. Height or Weight are too high", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 3. BMI Formula based on selected Unit of Measurement
                double bmi;
                if (spUOM.getSelectedItemPosition() == 0) {
                    bmi = weight / (height * height);
                } else {
                    bmi = 703 * weight / (height * height);
                }




                // 4. Display the BMI result with appropriate color
                if (bmi < 18.5) {
                    tvBMI.setTextColor(ContextCompat.getColor(this, R.color.BMIUnderweight));
                } else if (bmi < 25) {
                    tvBMI.setTextColor(ContextCompat.getColor(this, R.color.BMIHealthy));
                } else if (bmi < 30) {
                    tvBMI.setTextColor(ContextCompat.getColor(this, R.color.BMIOverweight));
                } else {
                    tvBMI.setTextColor(ContextCompat.getColor(this, R.color.BMIObese));
                }
                tvBMI.setText(String.format(Locale.getDefault(), "%.2f", bmi));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            }
        });
    }

}