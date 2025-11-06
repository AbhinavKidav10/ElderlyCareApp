package com.example.elderlycare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EmergencySOSActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_emergency_sos);

        Spinner spinnerTroubleCategories = findViewById(R.id.spinnerTroubleCategories);
        Button buttonCallEmergency = findViewById(R.id.buttonCallEmergency);

        // Populate spinner with categories and their corresponding phone numbers
        String[] categories = {"Heart Attack", "Fall Injury", "Fire", "Intruder Alert", "Medical Emergency"};
        String[] phoneNumbers = {"tel:112", "tel:911", "tel:101", "tel:100", "tel:999"}; // Replace with actual numbers as needed

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTroubleCategories.setAdapter(adapter);

        buttonCallEmergency.setOnClickListener(v -> {
            int selectedPosition = spinnerTroubleCategories.getSelectedItemPosition();
            String selectedNumber = phoneNumbers[selectedPosition];

            // Make the call
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse(selectedNumber));
            startActivity(intent);

            Toast.makeText(this, "Calling emergency number: " + selectedNumber, Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}