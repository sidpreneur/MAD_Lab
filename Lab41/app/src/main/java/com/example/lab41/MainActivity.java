package com.example.lab41;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn = findViewById(R.id.testButton);
        ToggleButton toggle = findViewById(R.id.testToggle);

        // Standard Button click using OnClickListener
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Using system built-in 'ic_dialog_alert' icon
                showCustomToast("Button Pressed!", android.R.drawable.ic_dialog_alert);
            }
        });

        // ToggleButton logic
        toggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (toggle.isChecked()) {
                    // System 'ic_menu_save' (checkmark) icon
                    showCustomToast("Toggle is ON", android.R.drawable.ic_menu_save);
                } else {
                    // System 'ic_menu_close_clear_cancel' (X) icon
                    showCustomToast("Toggle is OFF", android.R.drawable.ic_menu_close_clear_cancel);
                }
            }
        });
    }

    private void showCustomToast(String message, int iconId) {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.custom_toast, (ViewGroup) findViewById(R.id.custom_toast_container));

        ImageView img = layout.findViewById(R.id.toastImage);
        TextView txt = layout.findViewById(R.id.toastText);

        img.setImageResource(iconId);
        txt.setText(message);

        // Create and show the Toast
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(layout);
        toast.show();
    }
}