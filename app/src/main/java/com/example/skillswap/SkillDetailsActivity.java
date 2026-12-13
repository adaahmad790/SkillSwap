package com.example.skillswap;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class SkillDetailsActivity extends AppCompatActivity {

    TextView tvSkillName, tvSkillDescription;
    Button btnFindPartners;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skill_details);

        tvSkillName = findViewById(R.id.tvSkillName);
        tvSkillDescription = findViewById(R.id.tvSkillDescription);
        btnFindPartners = findViewById(R.id.btnFindPartners);

        String skill = getIntent().getStringExtra("skillName");

        if (skill == null || skill.trim().isEmpty()) {
            skill = "Programming";
        }

        tvSkillName.setText(skill);

        tvSkillDescription.setText(
                "Explore " + skill +
                        " and connect with students who can teach or learn this skill."
        );

        btnFindPartners.setOnClickListener(v -> {
            Intent intent = new Intent(
                    SkillDetailsActivity.this,
                    FindPartnersActivity.class
            );

            intent.putExtra("skillName", skill);
            startActivity(intent);
        });
    }
}
