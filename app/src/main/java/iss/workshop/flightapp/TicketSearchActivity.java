package iss.workshop.flightapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TicketSearchActivity extends AppCompatActivity {

    private EditText editTextAirline, editTextFlightNumber, editTextDate;
    private Button buttonSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket_search);

        editTextAirline = findViewById(R.id.editTextAirline);
        editTextFlightNumber = findViewById(R.id.editTextFlightNumber);
        editTextDate = findViewById(R.id.editTextDate);
        buttonSearch = findViewById(R.id.buttonSearch);

        buttonSearch.setOnClickListener(v -> {
            String airline = editTextAirline.getText().toString();
            String flightNumber = editTextFlightNumber.getText().toString();
            String date = editTextDate.getText().toString();

            if (airline.isEmpty() || flightNumber.isEmpty() || date.isEmpty()) {
                Toast.makeText(TicketSearchActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else {
                // 在这里添加搜索逻辑，例如通过API调用获取航班信息
                Toast.makeText(TicketSearchActivity.this, "Searching for tickets...", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
