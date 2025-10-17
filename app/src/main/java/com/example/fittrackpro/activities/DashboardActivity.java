package com.example.fittrackpro.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fittrackpro.R;

public class DashboardActivity extends AppCompatActivity {

    private Button btnHistory;
    private Button btnTracking;
    private Button btnExercises;
    private Button btnCreateSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);


        btnHistory = findViewById(R.id.btnHistory);
        btnTracking = findViewById(R.id.btnTracking);
        btnExercises = findViewById(R.id.btnExercises);
        btnCreateSession = findViewById(R.id.btnCreateSession);

        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, HistoryActivity.class);
            startActivity(intent);
        });


        btnTracking.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, TrackingActivity.class);
            startActivity(intent);
        });


        btnExercises.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ExercisesActivity.class);
            startActivity(intent);
        });

        btnCreateSession.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, CreateSessionActivity.class);
            startActivity(intent);
        });
    }
}
