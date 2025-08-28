package com.example.mycalci;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText a, b;
    Button ADD, SUB, MUL, DIV;
    TextView t;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Enable EdgeToEdge
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (rootView, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            rootView.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize all views
        a = findViewById(R.id.editTextFirstNumber);
        b = findViewById(R.id.editTextSecondNumber);
        ADD = findViewById(R.id.button);
        SUB = findViewById(R.id.button2);
        DIV = findViewById(R.id.button3);
        MUL = findViewById(R.id.button4);
        t = findViewById(R.id.textView);

        // Set button click listeners
        ADD.setOnClickListener(v -> {
            double num1 = Double.parseDouble(a.getText().toString());
            double num2 = Double.parseDouble(b.getText().toString());
            t.setText("Your Answer is " + (num1 + num2));
        });

        SUB.setOnClickListener(v -> {
            double num1 = Double.parseDouble(a.getText().toString());
            double num2 = Double.parseDouble(b.getText().toString());
            t.setText("Your Answer is " + (num1 - num2));
        });

        MUL.setOnClickListener(v -> {
            double num1 = Double.parseDouble(a.getText().toString());
            double num2 = Double.parseDouble(b.getText().toString());
            t.setText("Your Answer is " + (num1 * num2));
        });

        DIV.setOnClickListener(v -> {
            double num1 = Double.parseDouble(a.getText().toString());
            double num2 = Double.parseDouble(b.getText().toString());
            if (num2 != 0)
                t.setText("Your Answer is " + (num1 / num2));
            else
                t.setText("Cannot divide by zero");
        });
    }
}
