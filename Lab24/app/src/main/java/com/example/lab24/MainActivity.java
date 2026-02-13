package com.example.lab24;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText urlInput = findViewById(R.id.urlInput);
        Button btnGo = findViewById(R.id.btnGo);

        btnGo.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();

            if (!url.isEmpty()) {

                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://" + url;
                }


                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));


                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                } else {

                    startActivity(intent);
                }
            } else {
                Toast.makeText(this, "Please enter a URL", Toast.LENGTH_SHORT).show();
            }
        });
    }
}