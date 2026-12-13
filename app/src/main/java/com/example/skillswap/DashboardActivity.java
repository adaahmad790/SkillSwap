package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DashboardActivity extends AppCompatActivity {

    TextView tvProfile;
    TextView tabHome, tabExplore, tabRequests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Toolbar toolbar = findViewById(R.id.dashboardToolbar);
        setSupportActionBar(toolbar);

        tvProfile = findViewById(R.id.tvProfile);

        tabHome = findViewById(R.id.tabHome);
        tabExplore = findViewById(R.id.tabExplore);
        tabRequests = findViewById(R.id.tabRequests);

        // Profile
        tvProfile.setOnClickListener(v -> openProfile());

        // My Skills
        findViewById(R.id.btnMySkills).setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    MySkillsActivity.class
            ));
        });

        // Find Partners
        findViewById(R.id.btnFindPartners).setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    FindPartnersActivity.class
            ));
        });

        // My Requests
        findViewById(R.id.btnMyRequests).setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    MyRequestsActivity.class
            ));
        });

        // Bottom navigation
        tabHome.setOnClickListener(v -> {
            // Already on Dashboard
        });

        tabExplore.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    FindPartnersActivity.class
            ));
        });

        tabRequests.setOnClickListener(v -> {
            startActivity(new Intent(
                    DashboardActivity.this,
                    MyRequestsActivity.class
            ));
        });
    }

    private void openProfile() {
        startActivity(new Intent(
                DashboardActivity.this,
                ProfileActivity.class
        ));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_dashboard, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuProfile) {
            openProfile();
            return true;
        }

        if (id == R.id.menuLogout) {

            UserStorage.logout(this);

            Intent intent = new Intent(
                    DashboardActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
