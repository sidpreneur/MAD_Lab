package com.example.lab11;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView display;

    private void updateStatus(String message) {
        if (display != null) {
            display.append("\n> " + message);
        }
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        display = findViewById(R.id.lifecycleDisplay);
        updateStatus("onCreate() called");
    }

    @Override
    protected void onStart() {
        super.onStart();
        updateStatus("onStart() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStatus("onResume() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        updateStatus("onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        updateStatus("onStop() called");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        updateStatus("onRestart() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        Toast.makeText(this, "onDestroy() called", Toast.LENGTH_SHORT).show();
    }
}