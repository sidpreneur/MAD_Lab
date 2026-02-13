package com.example.lab43;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ToggleButton toggleMode;
    private ImageView imgMode;
    private Button btnChange;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toggleMode = findViewById(R.id.toggleMode);
        imgMode = findViewById(R.id.imgMode);
        btnChange = findViewById(R.id.btnChange);


        updateUI();


        toggleMode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateUI();
            }
        });


        btnChange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleMode.setChecked(!toggleMode.isChecked());
                updateUI();
            }
        });
    }

    private void updateUI() {
        String message;
        if (toggleMode.isChecked()) {
            message = "Current Mode: Wi-Fi";
            imgMode.setImageResource(android.R.drawable.ic_menu_share);
        } else {
            message = "Current Mode: Mobile Data";
            imgMode.setImageResource(android.R.drawable.ic_menu_send);
        }

        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}