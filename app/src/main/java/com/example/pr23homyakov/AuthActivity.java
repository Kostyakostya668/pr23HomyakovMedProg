package com.example.pr23homyakov;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AuthActivity extends AppCompatActivity {

    private EditText inputLogin;
    private Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        inputLogin = findViewById(R.id.inputLogin);
        nextButton = findViewById(R.id.nextButton);

        nextButton.setOnClickListener(v -> {
            String login = inputLogin.getText().toString().trim();

            if (login.isEmpty()) {
                inputLogin.setError("Введите email или телефон");
            } else {
                Toast.makeText(this, "Данные введены", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
