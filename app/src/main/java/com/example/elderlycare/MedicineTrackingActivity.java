package com.example.elderlycare;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MedicineTrackingActivity extends AppCompatActivity {

    private ArrayList<String> logs;
    private ArrayAdapter<String> adapter;
    private ListView logListView;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine_tracking);

        db = new DatabaseHelper(this);

        logs = db.getAllLogs();  // Load logs from the database
        logListView = findViewById(R.id.logListView);
        Button logButton = findViewById(R.id.logButton);
        Button clearButton = findViewById(R.id.clearButton);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, logs);
        logListView.setAdapter(adapter);

        logButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentTime = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
                String logEntry = "Medicine taken at " + currentTime;
                if (db.insertLog(logEntry)) {
                    logs.add(logEntry);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(MedicineTrackingActivity.this, "Log added", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MedicineTrackingActivity.this, "Error adding log", Toast.LENGTH_SHORT).show();
                }
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.clearAllLogs();
                logs.clear();
                adapter.notifyDataSetChanged();
                Toast.makeText(MedicineTrackingActivity.this, "All logs cleared", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        db.close();  // Close the database when the activity is destroyed
    }
}
