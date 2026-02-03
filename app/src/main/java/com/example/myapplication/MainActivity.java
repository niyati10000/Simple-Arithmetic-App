package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button b1, b2, b3, b4;
    EditText e1, e2;
    TextView t1;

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

        // Initialize Views
        b1 = findViewById(R.id.button5); // Add
        b2 = findViewById(R.id.button6); // Subtract
        b3 = findViewById(R.id.button7); // Multiply
        b4 = findViewById(R.id.button8); // Divide
        e1 = findViewById(R.id.editTextText1);
        e2 = findViewById(R.id.editTextText2);
        t1 = findViewById(R.id.textView3);

        // --- BUTTON 1: ADD ---
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(checkInput()) { // Optional: Check if fields are empty to prevent crash
                    double a = Double.parseDouble(e1.getText().toString());
                    double b = Double.parseDouble(e2.getText().toString());
                    double c = a + b;
                    t1.setText(String.valueOf(c));
                    Toast.makeText(MainActivity.this, "Add = " + c, Toast.LENGTH_LONG).show();
                }
            }
        }); // <--- Make sure this bracket is closed here!

        // --- BUTTON 2: SUBTRACT ---
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(checkInput()) {
                    double a = Double.parseDouble(e1.getText().toString());
                    double b = Double.parseDouble(e2.getText().toString());
                    double c = a - b;
                    t1.setText(String.valueOf(c));
                    Toast.makeText(MainActivity.this, "Sub = " + c, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // --- BUTTON 3: MULTIPLY ---
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(checkInput()) {
                    double a = Double.parseDouble(e1.getText().toString());
                    double b = Double.parseDouble(e2.getText().toString());
                    double c = a * b;
                    t1.setText(String.valueOf(c));
                    Toast.makeText(MainActivity.this, "Mul = " + c, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // --- BUTTON 4: DIVIDE ---
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(checkInput()) {
                    double a = Double.parseDouble(e1.getText().toString());
                    double b = Double.parseDouble(e2.getText().toString());
                    if (b == 0) {
                        Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    } else {
                        double c = a / b;
                        t1.setText(String.valueOf(c));
                        Toast.makeText(MainActivity.this, "Div = " + c, Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }

    // Helper method to prevent app crash if boxes are empty
    private boolean checkInput() {
        if (e1.getText().toString().isEmpty() || e2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please enter numbers first", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}