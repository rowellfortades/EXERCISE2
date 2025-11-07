package com.example.exercise2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import com.example.exercise2.R;

public class MainActivity extends AppCompatActivity {

    // Declare views
    TextView textViewTitle, textViewLabel;
    EditText editTextName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML views with Java
        textViewTitle = findViewById(R.id.textViewTitle);
        textViewLabel = findViewById(R.id.textViewTitle);
        editTextName = findViewById(R.id.editTextName);

        // Optional: set text programmatically
        textViewTitle.setText("User Information");
        textViewLabel.setText("Enter your name:");
    }
}
