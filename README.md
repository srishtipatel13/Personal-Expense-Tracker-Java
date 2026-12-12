# Personal Expense Tracker (Java)

A console-based expense tracker demonstrating core Java, OOP, collections, and date handling.

## Features
- Add expense entries (date, category, description, amount)
- View all expenses
- Filter expenses by category
- Calculate total spending
- Show spending summary by category
- Validate dates and positive amounts

## Tech
- Java 17+
- Object-oriented programming
- ArrayList and streams
- LocalDate
- Exception handling

## Run
```bash
javac -d out src/main/java/com/example/expense/*.java
java -cp out com.example.expense.Main
```

## Note
This educational version stores data in memory. Expenses are cleared when the program exits; it does not yet use a database or persistent file storage.
