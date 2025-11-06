package com.example.elderlycare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    @Override
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        CardView comm = findViewById(R.id.btnCommunity);
        comm.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, CommunityActivity.class)));

        CardView med = findViewById(R.id.btnMedicineReminder);
        med.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, MedicineReminderActivity.class)));

        CardView sos = findViewById(R.id.btnEmergencySOS);
        sos.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, EmergencySOSActivity.class)));

        CardView cart = findViewById(R.id.btnMagnifyingGlass);
        cart.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, MedicineCartActivity.class)));

        CardView nearby = findViewById(R.id.btnNearbyHospitals);
        nearby.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, NearbyHospitalsActivity.class)));

        CardView med_track = findViewById(R.id.btnMedicineTracking);
        med_track.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, MedicineTrackingActivity.class)));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}