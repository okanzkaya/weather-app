package com.example.weatherapp.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // Base URL for the OpenWeatherMap API
    private static final String BASE_URL = "https://api.openweathermap.org/";

    private static Retrofit retrofit = null;

    /**
     * Provides a singleton instance of Retrofit.
     *
     * @return The Retrofit instance.
     */
    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    // Add Gson converter to parse JSON responses into Java objects
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}

