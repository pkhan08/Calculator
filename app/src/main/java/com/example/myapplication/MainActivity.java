package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;   // <--- FIX 1: Import the Button class
import android.widget.TextView; // <--- FIX 2: Import the TextView class

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView tvDisplay;
    private double firstValue = 0;
    private String operator = "";
    private boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvDisplay = findViewById(R.id.tvDisplay);
    }

    // Handles Number Button Clicks (0-9 and dot)
    @SuppressLint("SetTextI18n")
    public void onNumberClick(View view) {
        if (isNewOp) {
            tvDisplay.setText("");
        }
        isNewOp = false;

        Button b = (Button) view;
        String currentText = tvDisplay.getText().toString();
        // Avoid starting with multiple zeros or multiple decimal points
        if (currentText.equals("0")) {
            currentText = "";
        }
        if (b.getText().toString().equals(".") && currentText.contains(".")) {
            return; // Do nothing if a decimal point already exists
        }
        tvDisplay.setText(currentText + b.getText().toString());
    }

    // Handles Operators (+, -, *, /, %)
    public void onOperatorClick(View view) {
        Button b = (Button) view;
        // Handle case where operator is clicked before any number
        if (tvDisplay.getText().toString().isEmpty()) {
            return;
        }
        operator = b.getText().toString();
        firstValue = Double.parseDouble(tvDisplay.getText().toString());
        isNewOp = true;
    }

    // Handles AC (Clear)
    public void onClearClick(View view) {
        tvDisplay.setText("0");
        firstValue = 0;
        operator = "";
        isNewOp = true;
    }

    // Handles Equals (=)
    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    public void onEqualClick(View view) {
        if (operator.isEmpty() || isNewOp) {
            return; // Do nothing if there's no operator or second number
        }

        double secondValue = Double.parseDouble(tvDisplay.getText().toString());
        double result = 0;

        switch (operator) {
            case "+":
                result = firstValue + secondValue;
                break;
            case "-":
                result = firstValue - secondValue;
                break;
            case "*":
                result = firstValue * secondValue;
                break;
            case "/":
                if (secondValue == 0) {
                    tvDisplay.setText("Error"); // Avoid division by zero
                    isNewOp = true;
                    return;
                }
                result = firstValue / secondValue;
                break;
            case "%":
                result = firstValue % secondValue;
                break;
        }

        // Display as integer if the result has no fractional part
        if (result == (long) result) {
            tvDisplay.setText(String.format("%d", (long) result));
        } else {
            tvDisplay.setText(String.format("%s", result));
        }
        isNewOp = true;
        operator = "";
    }
}
