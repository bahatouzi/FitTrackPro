package com.example.fittrackpro.activities;

import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.example.fittrackpro.R;
import com.example.fittrackpro.database.AppDatabase;
import com.example.fittrackpro.database.TrainingSession;
import com.example.fittrackpro.model.Exercise;
import com.example.fittrackpro.network.ApiClient;

import java.util.*;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateSessionActivity extends AppCompatActivity {

    private EditText etDate, etDuration;
    private Spinner spinnerExercise;
    private Button btnSave;

    //Liste pour stocker les exercices récupérés via l’API, et le nom de celui sélectionné
    private List<Exercise> exercises = new ArrayList<>();
    private String selectedExerciseName = "";

    private static final String CHANNEL_ID = "fittrack_channel";
    private static int notificationId = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_session);

        etDate = findViewById(R.id.etDate);
        etDuration = findViewById(R.id.etDuration);
        spinnerExercise = findViewById(R.id.spinnerExercise);
        btnSave = findViewById(R.id.btnSaveSession);

        //Quand on clique sur la date, un calendrier apparaît (via DatePickerDialog)
        etDate.setOnClickListener(v -> showDatePicker());
        //Quand on clique sur "Enregistrer", on appelle saveSession() pour valider les données
        btnSave.setOnClickListener(v -> saveSession());

        //chargement des exercices depuis l’API
        loadExercises();
    }

    private void showDatePicker() {
        //Récupère la date actuelle
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String date = year + "-" + (month + 1) + "-" + dayOfMonth;
            etDate.setText(date);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void loadExercises() {
        //Appelle l’API REST pour récupérer tous les exercices
        ApiClient.getFitnessApi().getExercises().enqueue(new Callback<List<Exercise>>() {
            @Override
            public void onResponse(Call<List<Exercise>> call, Response<List<Exercise>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    exercises = response.body();
                    List<String> names = new ArrayList<>();
                    for (Exercise ex : exercises) {
                        names.add(ex.name);
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(CreateSessionActivity.this,
                            android.R.layout.simple_spinner_item, names);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerExercise.setAdapter(adapter);

                    spinnerExercise.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                            selectedExerciseName = names.get(position);
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) { }
                    });
                }
            }

            @Override
            public void onFailure(Call<List<Exercise>> call, Throwable t) {
                Toast.makeText(CreateSessionActivity.this, "Erreur chargement exercices", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveSession() {
        String date = etDate.getText().toString().trim();
        String durationStr = etDuration.getText().toString().trim();

        if (date.isEmpty() || durationStr.isEmpty() || selectedExerciseName.isEmpty()) {
            Toast.makeText(this, "Remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        int duration = Integer.parseInt(durationStr);

        TrainingSession session = new TrainingSession(
                date,
                "Personnalisé",
                duration,
                0.0,
                0,
                selectedExerciseName
        );

        //Enregistre la séance en arrière-plan (Thread) dans la base Room
        new AsyncTask<TrainingSession, Void, Void>() {
            @Override
            protected Void doInBackground(TrainingSession... sessions) {
                AppDatabase.getInstance(getApplicationContext())
                        .trainingDao()
                        .insertSession(sessions[0]);
                return null;
            }

            @Override
            protected void onPostExecute(Void unused) {
                showNotification(selectedExerciseName);
                Toast.makeText(CreateSessionActivity.this, "Séance enregistrée ✅", Toast.LENGTH_SHORT).show();
                finish();
            }
        }.execute(session);
    }

    private void showNotification(String exerciseName) {

        Intent intent = new Intent(this, HistoryActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("🏋️ Séance planifiée")
                .setContentText("Tu as prévu : " + exerciseName)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH);

        NotificationManagerCompat manager = NotificationManagerCompat.from(this);

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS)
                != getPackageManager().PERMISSION_GRANTED) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 100);
            }
            return;
        }

        manager.notify(notificationId++, builder.build());
    }
}
