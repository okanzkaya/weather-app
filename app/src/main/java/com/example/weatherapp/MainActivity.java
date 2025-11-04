package com.example.weatherapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import com.example.weatherapp.model.WeatherResponse;
import com.example.weatherapp.network.RetrofitClient;
import com.example.weatherapp.network.WeatherApiService;
import com.squareup.picasso.Picasso;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String API_KEY = "fdfef50fd281188587ce2baf6ab42985";
    private WeatherApiService apiService;

    private SearchView searchView;
    private TextView tvCityName, tvTemperature, tvCondition, tvHumidity, tvMinMaxTemp, tvSunsetValue, tvSunriseValue;
    private ImageView ivWeatherIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        apiService = RetrofitClient.getClient().create(WeatherApiService.class);
        initViews();
        setupSearchView();
    }

    private void initViews() {
        searchView = findViewById(R.id.searchView);
        tvCityName = findViewById(R.id.tvCityName);
        tvTemperature = findViewById(R.id.tvTemperature);
        tvCondition = findViewById(R.id.tvCondition);
        ivWeatherIcon = findViewById(R.id.ivWeatherIcon);
        tvHumidity = findViewById(R.id.tvHumidity);
        tvMinMaxTemp = findViewById(R.id.tvMinMaxTemp);
        tvSunriseValue = findViewById(R.id.tvSunriseValue);
        tvSunsetValue = findViewById(R.id.tvSunsetValue);
    }

    private void setupSearchView() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                Log.d("WeatherApp", "onQueryTextSubmit: " + query);
                fetchWeatherData(query);
                searchView.clearFocus();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });
    }

    private void fetchWeatherData(String cityName) {
        Log.d("WeatherApp", "Fetching weather for: " + cityName);
        Call<WeatherResponse> call = apiService.getCurrentWeather(cityName, API_KEY, "metric");
        Log.d("WeatherApp", "Request URL: " + call.request().url());

        call.enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    updateUI(response.body());
                } else {
                    String errorMessage = "City not found. Please try again.";
                    if (response.errorBody() != null) {
                        try {
                            String errorJson = response.errorBody().string();
                            Log.e("WeatherApp", "API Error Response: " + errorJson);
                            if (errorJson.contains("message")) {
                                errorMessage = errorJson.split("\"message\":\"")[1].split("\"")[0];
                                errorMessage = errorMessage.substring(0, 1).toUpperCase() + errorMessage.substring(1);
                            }
                        } catch (IOException e) {
                            Log.e("WeatherApp", "Error parsing error body", e);
                        }
                    } else {
                        Log.e("WeatherApp", "API Error: " + response.message());
                    }
                    Toast.makeText(MainActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                Log.e("WeatherApp", "Network Failure: " + t.getMessage(), t);
                Toast.makeText(MainActivity.this, "Network error. Please check your connection.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateUI(WeatherResponse weatherData) {
        if (weatherData.getMain() == null || weatherData.getWeather() == null || weatherData.getWeather().isEmpty()) {
            Toast.makeText(MainActivity.this, "Invalid weather data", Toast.LENGTH_SHORT).show();
            return;
        }

        tvCityName.setText(String.format("%s, %s", weatherData.getName(), weatherData.getSys().getCountry()));
        tvTemperature.setText(String.format(Locale.getDefault(), "%.0f°C", weatherData.getMain().getTemp()));
        String description = weatherData.getWeather().get(0).getDescription();
        tvCondition.setText(description.substring(0, 1).toUpperCase() + description.substring(1));
        tvHumidity.setText(String.format(Locale.getDefault(), "%d%%", weatherData.getMain().getHumidity()));
        String minMax = String.format(Locale.getDefault(), "%.0f°C / %.0f°C",
                weatherData.getMain().getTempMin(),
                weatherData.getMain().getTempMax());
        tvMinMaxTemp.setText(minMax);
        tvSunriseValue.setText(formatTime(weatherData.getSys().getSunrise()));
        tvSunsetValue.setText(formatTime(weatherData.getSys().getSunset()));
        String iconCode = weatherData.getWeather().get(0).getIcon();
        String iconUrl = "https://openweathermap.org/img/wn/" + iconCode + "@2x.png";
        Picasso.get().load(iconUrl).into(ivWeatherIcon);
    }

    private String formatTime(long unixTimestamp) {
        Date date = new Date(unixTimestamp * 1000L);
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
        return sdf.format(date);
    }
}
