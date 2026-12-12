package com.example.expense;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ExpenseService service = new ExpenseService();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            menu();
            switch (readInt("Choose: ")) {
                case 1 -> addExpense();
                case 2 -> showAll();
                case 3 -> filterCategory();
                case 4 -> showTotal();
                case 5 -> showCategorySummary();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void menu() {
        System.out.println("\n=== Personal Expense Tracker ===");
        System.out.println("1. Add expense");
        System.out.println("2. View all expenses");
        System.out.println("3. Filter by category");
        System.out.println("4. Total spending");
        System.out.println("5. Category summary");
        System.out.println("0. Exit");
    }

    private static void addExpense() {
        LocalDate date;
        while (true) {
            System.out.print("Date (YYYY-MM-DD): ");
            try {
                date = LocalDate.parse(scanner.nextLine().trim());
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Example: 2026-12-12");
            }
        }
        String category = readText("Category (Food/Travel/Bills/etc.): ");
        String description = readText("Description: ");
        double amount = readPositiveDouble("Amount (₹): ");
        service.add(new Expense(date, category, description, amount));
        System.out.println("Expense recorded.");
    }

    private static void showAll() {
        if (service.getAll().isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        service.getAll().forEach(System.out::println);
    }

    private static void filterCategory() {
        String category = readText("Category to filter: ");
        var matches = service.byCategory(category);
        if (matches.isEmpty()) System.out.println("No expenses in that category.");
        else matches.forEach(System.out::println);
    }

    private static void showTotal() {
        System.out.printf("Total spending: ₹%.2f%n", service.total());
    }

    private static void showCategorySummary() {
        var totals = service.categoryTotals();
        if (totals.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        totals.forEach((category, total) ->
                System.out.printf("%-15s ₹%.2f%n", category, total));
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Value cannot be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double amount = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(amount) && amount > 0) return amount;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a valid positive amount.");
        }
    }
}
