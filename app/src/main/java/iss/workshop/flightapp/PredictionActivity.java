package iss.workshop.flightapp;


import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PredictionActivity extends AppCompatActivity {

    private TextView textViewPrediction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prediction);

        textViewPrediction = findViewById(R.id.textViewPrediction);

        // 这里可以添加获取预测的逻辑，例如通过API调用获取预测信息
        textViewPrediction.setText("Predicted Arrival Time: 24/07/2024 18:39\nPredicted Cancellation Rate: 0.6%");
    }
}
