package com.example.fittrackpro.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface TrainingDao {

    @Insert
    void insertSession(TrainingSession session);

    @Query("SELECT * FROM training_sessions ORDER BY id DESC")
    LiveData<List<TrainingSession>> getAllSessions();

    @Query("DELETE FROM training_sessions")
    void deleteAll();
}
