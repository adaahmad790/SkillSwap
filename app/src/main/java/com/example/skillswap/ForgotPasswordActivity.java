package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etEmail;
    Button btnSendRecovery;
    TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etEmail = findViewById(R.id.etEmail);
        btnSendRecovery = findViewById(R.id.btnSendRecovery);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnSendRecovery.setOnClickListener(v -> {
            String email = etEmail.getText().toString()
                    .trim().toLowerCase();

            if (email.isEmpty()) {
                etEmail.setError("Please enter your email");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter a valid email");
                return;
            }

            if (!UserStorage.userExists(this, email)) {
                Toast.makeText(this,
                        "No account found with this email",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(
                    ForgotPasswordActivity.this,
                    ResetPasswordActivity.class
            );

            intent.putExtra("email", email);
            startActivity(intent);
        });

        tvBackToLogin.setOnClickListener(v -> {
            startActivity(new Intent(
                    ForgotPasswordActivity.this,
                    LoginActivity.class
            ));
            finish();
        });
    }
}
