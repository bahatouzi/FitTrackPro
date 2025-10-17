package com.example.fittrackpro.activities;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fittrackpro.R;

public class ExerciseDetailActivity extends AppCompatActivity {

    private TextView tvTitle, tvMuscle, tvEquip, tvTimer;
    private Button btnStart, btnStop;

    private Handler handler = new Handler();
    private int seconds = 0;
    private boolean running = false;

    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            int minutes = seconds / 60;
            int secs = seconds % 60;
            String time = String.format("%02d:%02d", minutes, secs);
            tvTimer.setText(time);

            if (running) {
                seconds++;
                handler.postDelayed(this, 1000);
            }
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_detail);

        tvTitle = findViewById(R.id.tvTitle);
        tvMuscle = findViewById(R.id.tvMuscle);
        tvEquip = findViewById(R.id.tvEquip);
        tvTimer = findViewById(R.id.tvTimer);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);

        String name = getIntent().getStringExtra("name");
        String bodyPart = getIntent().getStringExtra("bodyPart");
        String equipment = getIntent().getStringExtra("equipment");

        tvTitle.setText(name);
        tvMuscle.setText("Muscle ciblé : " + bodyPart);
        tvEquip.setText("Équipement : " + equipment);


        btnStart.setOnClickListener(v -> {
            running = true;
            handler.post(runnable);
            btnStart.setEnabled(false);

            btnStop.setVisibility(Button.VISIBLE);
        });

        btnStop.setOnClickListener(v -> {
            running = false;
            handler.removeCallbacks(runnable);

            Toast.makeText(this, "Temps total : " + tvTimer.getText(), Toast.LENGTH_SHORT).show();

            btnStop.setVisibility(Button.GONE);
            btnStart.setEnabled(true);
            seconds = 0;
            tvTimer.setText("00:00");
        });
    }

    //Si l’utilisateur quitte la page ou change d’app : on arrête proprement le chrono
    @Override
    protected void onPause() {
        super.onPause();
        running = false;
        handler.removeCallbacks(runnable);
    }
}
