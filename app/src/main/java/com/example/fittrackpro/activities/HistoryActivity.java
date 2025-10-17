package com.example.fittrackpro.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fittrackpro.R;
import com.example.fittrackpro.adapters.TrainingAdapter;
import com.example.fittrackpro.database.AppDatabase;
import com.example.fittrackpro.database.TrainingSession;

import java.util.ArrayList;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TrainingAdapter adapter;
    private TextView tvNoData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recyclerViewHistory);
        tvNoData = findViewById(R.id.tvNoData);

        adapter = new TrainingAdapter(new ArrayList<>());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        AppDatabase.getInstance(this).trainingDao().getAllSessions().observe(this, new Observer<List<TrainingSession>>() {
            @Override
            public void onChanged(List<TrainingSession> sessions) {
                if (sessions.isEmpty()) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                    adapter.updateData(sessions);
                }
            }
        });
    }
}
