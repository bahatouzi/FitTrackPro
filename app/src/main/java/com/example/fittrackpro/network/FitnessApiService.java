package com.example.fittrackpro.network;

import com.example.fittrackpro.model.Exercise;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;

public interface FitnessApiService {

    @Headers({
            "X-RapidAPI-Key: YOUR_RAPIDAPI_KEY",
            "X-RapidAPI-Host: exercisedb.p.rapidapi.com"
    })
    @GET("exercises")
    Call<List<Exercise>> getExercises();
}
