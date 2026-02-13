package com.example.lab42;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Binding buttons from the layout
        Button btnMarshmallow = findViewById(R.id.btnMarshmallow);
        Button btnNougat = findViewById(R.id.btnNougat);
        Button btnOreo = findViewById(R.id.btnOreo);

        // Handling click events with system icons
        btnMarshmallow.setOnClickListener(v ->
                showCustomToast("Marshmallow", android.R.drawable.ic_menu_today));

        btnNougat.setOnClickListener(v ->
                showCustomToast("Nougat", android.R.drawable.ic_menu_manage));

        btnOreo.setOnClickListener(v ->
                showCustomToast("Oreo", android.R.drawable.ic_menu_view));
    }

    private void showCustomToast(String versionName, int iconResId) {
        // Use LayoutInflater to create the custom Toast view
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.custom_toast, (ViewGroup) findViewById(R.id.custom_toast_container));

        ImageView img = layout.findViewById(R.id.toastImage);
        TextView txt = layout.findViewById(R.id.toastText);

        img.setImageResource(iconResId);
        txt.setText("Version: " + versionName);

        // Creating and displaying the Toast
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(layout);
        toast.show();
    }
}