package com.example.elderlycare;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BillActivity extends AppCompatActivity {

    @Override
    @SuppressLint({"MissingInflatedId", "SetTextI18n"})
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bill);

        TextView tvBillTotal = findViewById(R.id.tvBillTotal);

        double totalCost = getIntent().getDoubleExtra("TOTAL_COST", 0);
        tvBillTotal.setText("Total: Rs. " + totalCost);
    }
}