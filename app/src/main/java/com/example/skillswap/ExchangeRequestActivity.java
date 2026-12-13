package com.example.skillswap;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ExchangeRequestActivity extends AppCompatActivity {

    TextView tvRequestStudent, tvRequestSkill;
    Button btnConfirmRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exchange_request);

        tvRequestStudent = findViewById(R.id.tvRequestStudent);
        tvRequestSkill = findViewById(R.id.tvRequestSkill);
        btnConfirmRequest = findViewById(R.id.btnConfirmRequest);

        String studentName = getIntent().getStringExtra("studentName");
        String skillName = getIntent().getStringExtra("skillName");

        if (studentName != null) {
            tvRequestStudent.setText(studentName);
        }

        if (skillName != null) {
            tvRequestSkill.setText(skillName);
        }

        btnConfirmRequest.setOnClickListener(v -> {
            Toast.makeText(
                    ExchangeRequestActivity.this,
                    "Request submitted!",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
