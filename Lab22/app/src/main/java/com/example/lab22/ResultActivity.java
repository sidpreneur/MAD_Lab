package com.example.lab22;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView resText = findViewById(R.id.resultLabel);
        Button back = findViewById(R.id.btnBack);

        double n1 = Double.parseDouble(getIntent().getStringExtra("N1"));
        double n2 = Double.parseDouble(getIntent().getStringExtra("N2"));
        String op = getIntent().getStringExtra("OP");
        double result = 0;

        switch (op) {
            case "+": result = n1 + n2; break;
            case "-": result = n1 - n2; break;
            case "*": result = n1 * n2; break;
            case "/": result = n1 / n2; break;
        }

        // Format: Num1 operator num2 = result
        resText.setText(n1 + " " + op + " " + n2 + " = " + result);

        back.setOnClickListener(v -> finish()); // finish() returns to previous activity
    }
}