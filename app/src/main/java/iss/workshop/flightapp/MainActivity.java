package iss.workshop.flightapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupMenu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void showPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenuInflater().inflate(R.menu.menu_main, popup.getMenu());
        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem menuItem) {
                int id = menuItem.getItemId();
                if (id == R.id.home) {
                    navigateHome(view);
                    return true;
                } else if (id == R.id.flight_tracker) {
                    navigateFlightTracker(view);
                    return true;
                } else if (id == R.id.account) {
                    navigateAccount(view);
                    return true;
                } else if (id == R.id.logout) {
                    navigateLogout(view);
                    return true;
                } else if (id == R.id.notifications) {
                    navigateNotifications(view);
                    return true;
                } else if (id == R.id.about) {
                    navigateAbout(view);
                    return true;
                }
                return false;
            }
        });
        popup.show();
    }


    public void navigateTicketSearch(View view) {
        startActivity(new Intent(this, TicketSearchActivity.class));
    }

    public void navigateFlightTracker(View view) {
        startActivity(new Intent(this, FlightTrackerActivity.class));
    }

    public void navigatePrediction(View view) {
        startActivity(new Intent(this, PredictionActivity.class));
    }

    public void navigateWeatherForecast(View view) {
        startActivity(new Intent(this, WeatherForecastActivity.class));
    }

    public void navigateLogin(View view) {
        startActivity(new Intent(this, LoginActivity.class));
    }

    public void navigateRegister(View view) {
        startActivity(new Intent(this, RegisterActivity.class));
    }

    // Navigation methods for header and footer
    public void navigateHome(View view) {
        startActivity(new Intent(this, MainActivity.class));
    }

    public void navigateAccount(View view) {
        startActivity(new Intent(this, AccountActivity.class));
    }

    public void navigateLogout(View view) {
        // Implement logout logic
    }

    public void navigateNotifications(View view) {
        startActivity(new Intent(this, NotificationActivity.class));
    }

    public void navigateAbout(View view) {
        startActivity(new Intent(this, AboutActivity.class));
    }
}
