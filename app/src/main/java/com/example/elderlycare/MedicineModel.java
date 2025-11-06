package com.example.elderlycare;

public class MedicineModel {
    private final String name;
    private final double price;
    private int availableQuantity;

    public MedicineModel(String name, double price, int availableQuantity) {
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void reduceQuantity(int qty) {
        if (availableQuantity >= qty) {
            availableQuantity -= qty;
        }
    }

    public void increaseQuantity(int qty) {
        availableQuantity += qty;
    }
}