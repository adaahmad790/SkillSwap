package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNewPassword, etConfirmPassword;
    Button btnResetPassword;
    TextView tvBackToLogin;

    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        email = getIntent().getStringExtra("email");

        if (email == null || email.isEmpty()
                || !UserStorage.userExists(this, email)) {
            Toast.makeText(this,
                    "Invalid password reset request",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        btnResetPassword.setOnClickListener(v -> {
            String password = etNewPassword.getText()
                    .toString().trim();

            String confirmPassword = etConfirmPassword.getText()
                    .toString().trim();

            if (password.isEmpty()) {
                etNewPassword.setError("Enter new password");
                return;
            }

            if (password.length() < 6) {
                etNewPassword.setError(
                        "Password must be at least 6 characters");
                return;
            }

            if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError(
                        "Passwords do not match");
                return;
            }

            boolean updated = UserStorage.resetPassword(
                    this, email, password
            );

            if (updated) {
                Toast.makeText(this,
                        "Password reset successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        ResetPasswordActivity.this,
                        LoginActivity.class
                );

                intent.putExtra("email", email);
                intent.addFlags(
                        Intent.FLAG_ACTIVITY_CLEAR_TOP
                                | Intent.FLAG_ACTIVITY_NEW_TASK
                );

                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this,
                        "Password reset failed",
                        Toast.LENGTH_SHORT).show();
            }
        });

        tvBackToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ResetPasswordActivity.this,
                    LoginActivity.class
            );
            intent.putExtra("email", email);
            startActivity(intent);
            finish();
        });
    }
}
