package com.example.lab44;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    CheckBox cbPizza, cbBurger, cbPasta;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cbPizza = findViewById(R.id.cbPizza);
        cbBurger = findViewById(R.id.cbBurger);
        cbPasta = findViewById(R.id.cbPasta);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            StringBuilder result = new StringBuilder();
            int totalAmount = 0;

            if (cbPizza.isChecked()) {
                result.append("Pizza: $10\n");
                totalAmount += 10;
            }
            if (cbBurger.isChecked()) {
                result.append("Burger: $5\n");
                totalAmount += 5;
            }
            if (cbPasta.isChecked()) {
                result.append("Pasta: $8\n");
                totalAmount += 8;
            }


            cbPizza.setEnabled(false);
            cbBurger.setEnabled(false);
            cbPasta.setEnabled(false);
            btnSubmit.setEnabled(false);


            Intent intent = new Intent(this, OrderSummaryActivity.class);
            intent.putExtra("ORDER_DETAILS", result.toString());
            intent.putExtra("TOTAL", totalAmount);
            startActivity(intent);
        });
    }
}