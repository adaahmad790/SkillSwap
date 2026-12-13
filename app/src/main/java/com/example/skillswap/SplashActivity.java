package com.example.skillswap;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    private Runnable navigationRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.splashLogo);
        TextView appName = findViewById(R.id.splashAppName);

        Animation animation = AnimationUtils.loadAnimation(
                this, R.anim.splash_animation
        );

        logo.startAnimation(animation);
        appName.startAnimation(animation);

        navigationRunnable = () -> {

            Intent intent;

            String currentEmail =
                    UserStorage.getCurrentEmail(this);

            if (currentEmail != null &&
                    !currentEmail.isEmpty()) {

                intent = new Intent(
                        SplashActivity.this,
                        DashboardActivity.class
                );

            } else {

                intent = new Intent(
                        SplashActivity.this,
                        LoginActivity.class
                );
            }

            startActivity(intent);
            finish();
        };

        handler.postDelayed(navigationRunnable, 3000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (navigationRunnable != null) {
            handler.removeCallbacks(navigationRunnable);
        }
    }
}
