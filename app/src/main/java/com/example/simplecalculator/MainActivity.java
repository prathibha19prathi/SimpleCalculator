package com.example.simplecalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etNumber1, etNumber2;
    TextView tvResult;
    Button btnAdd, btnSubtract, btnMultiply, btnDivide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        tvResult = findViewById(R.id.tvResult);

        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);

        // Button click listeners
        btnAdd.setOnClickListener(v -> {
            Double[] numbers = getNumbers();
            if (numbers != null) {
                tvResult.setText("Result: " + (numbers[0] + numbers[1]));
            }
        });

        btnSubtract.setOnClickListener(v -> {
            Double[] numbers = getNumbers();
            if (numbers != null) {
                tvResult.setText("Result: " + (numbers[0] - numbers[1]));
            }
        });

        btnMultiply.setOnClickListener(v -> {
            Double[] numbers = getNumbers();
            if (numbers != null) {
                tvResult.setText("Result: " + (numbers[0] * numbers[1]));
            }
        });

        btnDivide.setOnClickListener(v -> {
            Double[] numbers = getNumbers();
            if (numbers != null) {
                if (numbers[1] == 0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                } else {
                    tvResult.setText("Result: " + (numbers[0] / numbers[1]));
                }
            }
        });
    }

    // Helper method to read numbers safely
    private Double[] getNumbers() {
        String num1 = etNumber1.getText().toString();
        String num2 = etNumber2.getText().toString();

        if (num1.isEmpty() || num2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return null;
        }

        return new Double[]{Double.parseDouble(num1), Double.parseDouble(num2)};
    }
}
