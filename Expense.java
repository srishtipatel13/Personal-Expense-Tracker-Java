package com.example.expense;

import java.time.LocalDate;

public class Expense {
    private final LocalDate date;
    private final String category;
    private final String description;
    private final double amount;

    public Expense(LocalDate date, String category, String description, double amount) {
        if (date == null) throw new IllegalArgumentException("Date is required.");
        if (category == null || category.isBlank()) throw new IllegalArgumentException("Category is required.");
        if (description == null || description.isBlank()) throw new IllegalArgumentException("Description is required.");
        if (!Double.isFinite(amount) || amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        this.date = date;
        this.category = category.trim();
        this.description = description.trim();
        this.amount = amount;
    }

    public LocalDate getDate() { return date; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return String.format("%s | %-15s | %-25s | ₹%.2f", date, category, description, amount);
    }
}
