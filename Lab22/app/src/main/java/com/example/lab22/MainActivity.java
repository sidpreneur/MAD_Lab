package com.example.lab22;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText n1, n2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        n1 = findViewById(R.id.num1);
        n2 = findViewById(R.id.num2);

        findViewById(R.id.btnAdd).setOnClickListener(v -> calculate("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> calculate("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> calculate("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String op) {
        String val1 = n1.getText().toString();
        String val2 = n2.getText().toString();

        if (!val1.isEmpty() && !val2.isEmpty()) {
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("N1", val1);
            intent.putExtra("N2", val2);
            intent.putExtra("OP", op);
            startActivity(intent);
        }
    }
}