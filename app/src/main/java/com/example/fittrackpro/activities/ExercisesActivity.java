package com.example.fittrackpro.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fittrackpro.R;
import com.example.fittrackpro.adapters.ExerciseAdapter;
import com.example.fittrackpro.model.Exercise;
import com.example.fittrackpro.network.ApiClient;
import com.example.fittrackpro.network.FitnessApiService;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ExercisesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;

    //connecte les données à la RecyclerVie
    private ExerciseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercises);

        recyclerView = findViewById(R.id.recyclerViewExercises);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ExerciseAdapter(new ArrayList<>(), exercise -> {

            Intent intent = new Intent(ExercisesActivity.this, ExerciseDetailActivity.class);
            intent.putExtra("name", exercise.name);
            intent.putExtra("bodyPart", exercise.bodyPart);
            intent.putExtra("equipment", exercise.equipment);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        fetchExercises();
    }

    private void fetchExercises() {
        FitnessApiService api = ApiClient.getFitnessApi();
        api.getExercises().enqueue(new Callback<List<Exercise>>() {
            @Override
            public void onResponse(Call<List<Exercise>> call, Response<List<Exercise>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setData(response.body());
                } else {
                    Toast.makeText(ExercisesActivity.this, "Aucune donnée reçue", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Exercise>> call, Throwable t) {
                Toast.makeText(ExercisesActivity.this, "Erreur de réseau", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
