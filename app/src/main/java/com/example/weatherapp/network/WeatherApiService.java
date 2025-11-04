package com.example.weatherapp.network;

import com.example.weatherapp.model.WeatherResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherApiService {

    /**
     * Fetches the current weather for a specific city.
     * Example URL: api.openweathermap.org/data/2.5/weather?q={city name}&appid={API key}&units=metric
     *
     * @param cityName The name of the city to get weather for.
     * @param apiKey   Your unique API key.
     * @param units    Units of measurement (e.g., "metric" for Celsius, "imperial" for Fahrenheit).
     * @return A Retrofit Call object that can be executed to get the WeatherResponse.
     */
    @GET("data/2.5/weather")
    Call<WeatherResponse> getCurrentWeather(
            @Query("q") String cityName,
            @Query("appid") String apiKey,
            @Query("units") String units
    );
}

