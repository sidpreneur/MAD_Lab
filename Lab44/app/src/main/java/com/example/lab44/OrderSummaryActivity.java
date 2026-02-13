package com.example.lab44;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        TextView tvDetails = findViewById(R.id.tvDetails);
        TextView tvTotal = findViewById(R.id.tvTotal);

        // Get data from intent
        String details = getIntent().getStringExtra("ORDER_DETAILS");
        int total = getIntent().getIntExtra("TOTAL", 0);

        tvDetails.setText(details);
        tvTotal.setText("Total Cost: $" + total);
    }
}