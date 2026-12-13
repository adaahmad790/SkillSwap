package com.example.skillswap;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MyRequestsActivity extends AppCompatActivity {

    TextView tvRequests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_requests);

        tvRequests = findViewById(R.id.tvRequests);

        ArrayList<String> requests =
                RequestStorage.getRequests(this);

        if (requests.isEmpty()) {
            tvRequests.setText("No requests sent yet.");
        } else {
            StringBuilder result = new StringBuilder();

            for (String request : requests) {
                result.append("• ")
                        .append(request)
                        .append("\n\n");
            }

            tvRequests.setText(result.toString());
        }
    }
}