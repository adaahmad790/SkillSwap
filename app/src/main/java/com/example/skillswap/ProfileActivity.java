package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvProfileName, tvProfileEmail;
    TextView tvNameDetail, tvEmailDetail;
    TextView tvTeachSkillsDetail, tvLearnSkillsDetail;

    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);

        tvNameDetail = findViewById(R.id.tvNameDetail);
        tvEmailDetail = findViewById(R.id.tvEmailDetail);

        tvTeachSkillsDetail =
                findViewById(R.id.tvTeachSkillsDetail);

        tvLearnSkillsDetail =
                findViewById(R.id.tvLearnSkillsDetail);

        btnLogout = findViewById(R.id.btnLogout);

        // Get logged-in user's information
        String name = UserStorage.getCurrentName(this);
        String email = UserStorage.getCurrentEmail(this);

        String teachSkills = UserStorage.getTeachSkills(this);
        String learnSkills = UserStorage.getLearnSkills(this);

        // Display profile information
        tvProfileName.setText(name);
        tvNameDetail.setText(name);

        tvProfileEmail.setText(email);
        tvEmailDetail.setText(email);

        tvTeachSkillsDetail.setText(
                teachSkills.isEmpty()
                        ? "No teaching skills added yet."
                        : teachSkills
        );

        tvLearnSkillsDetail.setText(
                learnSkills.isEmpty()
                        ? "No learning skills added yet."
                        : learnSkills
        );

        // Logout
        btnLogout.setOnClickListener(v -> {

            UserStorage.logout(this);

            Intent intent = new Intent(
                    ProfileActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}
