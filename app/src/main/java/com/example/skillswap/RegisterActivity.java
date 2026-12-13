package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etConfirmPassword;
    Button btnRegister;
    TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString()
                    .trim().toLowerCase();
            String password = etPassword.getText()
                    .toString().trim();
            String confirmPassword = etConfirmPassword.getText()
                    .toString().trim();

            if (name.isEmpty()) {
                etName.setError("Enter your name");
                return;
            }

            if (email.isEmpty()) {
                etEmail.setError("Enter your email");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter a valid email");
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Enter password");
                return;
            }

            if (password.length() < 6) {
                etPassword.setError(
                        "Password must be at least 6 characters");
                return;
            }

            if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError(
                        "Passwords do not match");
                return;
            }

            // Check whether email already exists
            if (UserStorage.userExists(this, email)) {
                etEmail.setError("Email already registered");

                Toast.makeText(this,
                        "An account with this email already exists",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Save new user
            UserStorage.registerUser(
                    this, name, email, password
            );

            Toast.makeText(this,
                    "Registration successful!",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    RegisterActivity.this,
                    LoginActivity.class
            );

            intent.putExtra("email", email);
            startActivity(intent);
            finish();
        });

        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(
                    RegisterActivity.this,
                    LoginActivity.class
            ));
            finish();
        });
    }
}
