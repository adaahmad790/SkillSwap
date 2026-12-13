package com.example.skillswap;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StudentProfileActivity extends AppCompatActivity {

    TextView tvStudentName, tvStudentEmail;
    TextView tvTeachSkills, tvLearnSkills;
    Button btnSendRequest;

    String name, email, teachSkills, learnSkills;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        tvStudentName = findViewById(R.id.tvStudentName);
        tvStudentEmail = findViewById(R.id.tvStudentEmail);
        tvTeachSkills = findViewById(R.id.tvTeachSkills);
        tvLearnSkills = findViewById(R.id.tvLearnSkills);
        btnSendRequest = findViewById(R.id.btnSendRequest);

        name = getIntent().getStringExtra("name");
        email = getIntent().getStringExtra("email");
        teachSkills = getIntent().getStringExtra("teachSkills");
        learnSkills = getIntent().getStringExtra("learnSkills");

        if (name == null) name = "Student";
        if (email == null) email = "No email available";
        if (teachSkills == null) teachSkills = "Not specified";
        if (learnSkills == null) learnSkills = "Not specified";

        tvStudentName.setText(name);
        tvStudentEmail.setText(email);
        tvTeachSkills.setText(teachSkills);
        tvLearnSkills.setText(learnSkills);

        btnSendRequest.setOnClickListener(v -> {

            RequestStorage.saveRequest(
                    StudentProfileActivity.this,
                    name,
                    teachSkills
            );

            Toast.makeText(
                    StudentProfileActivity.this,
                    "Exchange request sent to " + name + "!",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
