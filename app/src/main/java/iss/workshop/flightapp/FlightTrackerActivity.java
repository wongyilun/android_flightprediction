package iss.workshop.flightapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FlightTrackerActivity extends AppCompatActivity {

    private TextView textViewFlightStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flight_tracker);

        textViewFlightStatus = findViewById(R.id.textViewFlightStatus);

        // 这里可以添加获取航班状态的逻辑，例如通过API调用获取航班信息
        textViewFlightStatus.setText("Flight Status: On Time");
    }
}
