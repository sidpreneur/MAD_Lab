package com.example.lab32;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize the ListView
        ListView listView = findViewById(R.id.sportsListView);

        // 2. Data source: A simple array of sports
        String[] sports = {"Basketball", "Football", "Cricket", "Tennis", "Volleyball", "Swimming"};

        // 3. Set up the ArrayAdapter
        // We use the built-in simple_list_item_1 for a basic text row
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                sports
        );

        // 4. Bind the adapter to the list
        listView.setAdapter(adapter);

        // 5. Handle clicks (Selection)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedSport = sports[position];
            // Display a message showing the selected sport
            Toast.makeText(MainActivity.this, "Selected: " + selectedSport, Toast.LENGTH_SHORT).show();
        });
    }
}