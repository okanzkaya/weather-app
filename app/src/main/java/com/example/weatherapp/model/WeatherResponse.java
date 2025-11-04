package com.example.weatherapp.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * This is the main "POJO" (Plain Old Java Object) class.
 * It models the entire JSON response from the OpenWeatherMap API.
 * Gson uses the @SerializedName annotation to map JSON keys to our Java fields.
 */
public class WeatherResponse {

    @SerializedName("weather")
    private List<Weather> weather;

    @SerializedName("main")
    private Main main;

    @SerializedName("sys")
    private Sys sys;

    @SerializedName("name")
    private String name; // City name

    // --- Getters for the main fields ---

    public List<Weather> getWeather() {
        return weather;
    }

    public Main getMain() {
        return main;
    }

    public Sys getSys() {
        return sys;
    }

    public String getName() {
        return name;
    }

    /**
     * Nested class to represent the "weather" array in the JSON
     */
    public static class Weather {
        @SerializedName("main")
        private String main; // e.g., "Clouds"

        @SerializedName("description")
        private String description; // e.g., "broken clouds"

        @SerializedName("icon")
        private String icon; // e.g., "04d"

        // --- Getters ---
        public String getMain() { return main; }
        public String getDescription() { return description; }
        public String getIcon() { return icon; }
    }

    /**
     * Nested class to represent the "main" object in the JSON
     */
    public static class Main {
        @SerializedName("temp")
        private double temp;

        @SerializedName("temp_min")
        private double tempMin;

        @SerializedName("temp_max")
        private double tempMax;

        @SerializedName("humidity")
        private int humidity;

        // --- Getters ---
        public double getTemp() { return temp; }
        public double getTempMin() { return tempMin; }
        public double getTempMax() { return tempMax; }
        public int getHumidity() { return humidity; }
    }

    /**
     * Nested class to represent the "sys" object in the JSON
     */
    public static class Sys {
        @SerializedName("country")
        private String country; // e.g., "US"

        @SerializedName("sunrise")
        private long sunrise; // Unix timestamp

        @SerializedName("sunset")
        private long sunset; // Unix timestamp

        // --- Getters ---
        public String getCountry() { return country; }
        public long getSunrise() { return sunrise; }
        public long getSunset() { return sunset; }
    }
}

