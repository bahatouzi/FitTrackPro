package com.example.fittrackpro.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String WEATHER_BASE_URL = "https://api.open-meteo.com/v1/";
    private static Retrofit weatherRetrofit;

    public static WeatherApiService getWeatherApi() {
        if (weatherRetrofit == null) {
            weatherRetrofit = new Retrofit.Builder()
                    .baseUrl(WEATHER_BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return weatherRetrofit.create(WeatherApiService.class);
    }


    private static final String FITNESS_BASE_URL = "https://exercisedb.p.rapidapi.com/";
    private static Retrofit fitnessRetrofit;

    public static FitnessApiService getFitnessApi() {
        if (fitnessRetrofit == null) {
            fitnessRetrofit = new Retrofit.Builder()
                    .baseUrl(FITNESS_BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return fitnessRetrofit.create(FitnessApiService.class);
    }
}
