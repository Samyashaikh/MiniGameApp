package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    // Declare UI components
    EditText etUser, etEmail, etPass, etCountry, etAge;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize components
        etUser = findViewById(R.id.reg_username);
        etEmail = findViewById(R.id.reg_email);
        etPass = findViewById(R.id.reg_password);
        etCountry = findViewById(R.id.reg_country);
        etAge = findViewById(R.id.reg_age);
        btnRegister = findViewById(R.id.btn_Register);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get data from EditTexts
                String username = etUser.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String password = etPass.getText().toString().trim();
                String country = etCountry.getText().toString().trim();
                String ageString = etAge.getText().toString().trim();

                // Simple validation
                if (username.isEmpty() || email.isEmpty() || password.isEmpty() || country.isEmpty() || ageString.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Please fill all details", Toast.LENGTH_SHORT).show();
                } else {
                    // Logic to save user data would happen here (e.g., Firebase or SQLite)

                    int age = Integer.parseInt(ageString);

                    Toast.makeText(RegisterActivity.this, "Registration Successful, " + username, Toast.LENGTH_LONG).show();

                    // Close this activity and go back to Login
                    finish();
                    Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
                    startActivity(intent);
                    finish();
                }
                // Inside btnRegister.setOnClickListener after validation
            }
        });
    }
}