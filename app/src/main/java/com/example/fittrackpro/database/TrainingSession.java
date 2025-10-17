package com.example.fittrackpro.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "training_sessions")
public class TrainingSession {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String date;
    public String type;
    public int duration;
    public double distance;
    public int steps;

    public String exerciseName;

    public TrainingSession(String date, String type, int duration, double distance, int steps, String exerciseName) {
        this.date = date;
        this.type = type;
        this.duration = duration;
        this.distance = distance;
        this.steps = steps;
        this.exerciseName = exerciseName;
    }
}
