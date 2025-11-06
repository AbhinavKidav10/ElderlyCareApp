package com.example.elderlycare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MedicineCartActivity extends AppCompatActivity {

    private final List<MedicineModel> medicineList = new ArrayList<>();
    private double totalCost = 0;
    private TextView tvTotalPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine_cart);

        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        ListView lvMedicines = findViewById(R.id.lvMedicines);
        Button btnConfirmSelection = findViewById(R.id.btnConfirmSelection);

        medicineList.add(new MedicineModel("Paracetamol", 50, 50));
        medicineList.add(new MedicineModel("Aspirin", 90, 30));
        medicineList.add(new MedicineModel("Ibuprofen", 100, 20));

        MedicineAdapter adapter = new MedicineAdapter(this, medicineList);
        lvMedicines.setAdapter(adapter);

        btnConfirmSelection.setOnClickListener(v -> {
            Intent intent = new Intent(MedicineCartActivity.this, BillActivity.class);
            intent.putExtra("TOTAL_COST", totalCost);
            startActivity(intent);
        });
    }

    @SuppressLint("SetTextI18n")
    public void addMedicineToCart(MedicineModel medicine, int qty) {
        if (qty > medicine.getAvailableQuantity()) {
            return;
        }
        medicine.reduceQuantity(qty);
        totalCost += medicine.getPrice() * qty;
        updateTotalCost();
    }

    @SuppressLint("SetTextI18n")
    public void removeMedicineFromCart(MedicineModel medicine, int qty) {
        medicine.increaseQuantity(qty);
        totalCost -= medicine.getPrice() * qty;
        updateTotalCost();
    }

    @SuppressLint("SetTextI18n")
    private void updateTotalCost() {
        tvTotalPrice.setText("Total: Rs. " + totalCost);
    }
}