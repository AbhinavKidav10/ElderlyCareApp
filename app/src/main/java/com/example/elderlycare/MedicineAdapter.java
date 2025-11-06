package com.example.elderlycare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class MedicineAdapter extends ArrayAdapter<MedicineModel> {
    private final List<MedicineModel> medicines;

    public MedicineAdapter(@NonNull Context context, List<MedicineModel> medicines) {
        super(context, R.layout.medicine_item, medicines);
        this.medicines = medicines;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.medicine_item, parent, false);
        }

        MedicineModel medicine = medicines.get(position);

        // Set the medicine name in the TextView
        TextView medicineNameTextView = convertView.findViewById(R.id.medicineName);
        medicineNameTextView.setText(medicine.getName());

        // Set up CheckBox and EditText
        CheckBox medicineCheckBox = convertView.findViewById(R.id.cbMedicine);
        EditText quantityInput = convertView.findViewById(R.id.etQuantity);

        medicineCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String quantityText = quantityInput.getText().toString().trim();
            if (!quantityText.isEmpty()) {
                int qty = Integer.parseInt(quantityText);
                if (isChecked && qty <= medicine.getAvailableQuantity()) {
                    ((MedicineCartActivity) getContext()).addMedicineToCart(medicine, qty);
                } else if (!isChecked) {
                    ((MedicineCartActivity) getContext()).removeMedicineFromCart(medicine, qty);
                }
            }
        });

        return convertView;
    }
}