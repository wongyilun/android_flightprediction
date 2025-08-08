package iss.workshop.flightapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WeatherForecastActivity extends AppCompatActivity {

    private EditText editTextCity, editTextStartDate, editTextEndDate;
    private Button buttonGetWeather;
    private TextView textViewWeather;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather_forecast);

        editTextCity = findViewById(R.id.editTextCity);
        editTextStartDate = findViewById(R.id.editTextStartDate);
        editTextEndDate = findViewById(R.id.editTextEndDate);
        buttonGetWeather = findViewById(R.id.buttonGetWeather);
        textViewWeather = findViewById(R.id.textViewWeather);

        buttonGetWeather.setOnClickListener(v -> {
            String city = editTextCity.getText().toString();
            String startDate = editTextStartDate.getText().toString();
            String endDate = editTextEndDate.getText().toString();

            if (city.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
                textViewWeather.setText("Please fill in all fields");
            } else {
                // 在这里添加获取天气预测的逻辑，例如通过API调用获取天气信息
                textViewWeather.setText("Weather data for " + city + " from " + startDate + " to " + endDate);
            }
        });
    }
}
