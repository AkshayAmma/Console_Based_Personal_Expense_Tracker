package Personal_Expense_Tracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager

{

    private List<Expense> expenses = new ArrayList<>();
    private int nextId = 1;
    private double totalExpenses = 0;

    public void addExpense(double amount, String category, String description) {
        Expense expense = new Expense();
        expense.setId(nextId++);
        expense.setDate(LocalDate.now());
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setDescription(description);
        totalExpenses += amount;

        expenses.add(expense);
        saveToFile();
        System.out.println("Expense Added Successfully!");
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No Such Expense Available");
            return;
        }

        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    public void searchByCategory(String category) {
        boolean found = false;

        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                System.out.println(e);
                found = true;

            }
        }
        if (!found) {
            System.out.println("No Expense Found In Category : " + category);
        }
    }

    public void searchByDate(LocalDate date) {
        boolean found = false;

        for (Expense e : expenses) {
            if (e.getDate().equals(date)) {
                System.out.println(e);
                found = true;

            }
        }
        if (!found) {
            System.out.println("No Expenses Found on Date: " + date);
        }
    }

    public void searchByAmountRange(double min, double max) {
        boolean found = false;

        for (Expense e : expenses) {
            if (e.getAmount() >= min && e.getAmount() <= max) {
                System.out.println(e);
                found = true;

            }
        }

        if (!found) {
            System.out.println("No Expense Found in Range : " + min + " - " + max);
        }
    }

    public void deleteExpense(int id) {
        boolean found = false;
        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId() == id) {
                totalExpenses -= expenses.get(i).getAmount();

                expenses.remove(i);
                found = true;
                System.out.println("Expense Deleted Successfully!");
                saveToFile();
                break;
            }
        }

        if (!found) {
            System.out.println("No Expense Found With Id: " + id);
        }

    }

    public void saveToFile() {
        Path path = Paths.get("expenses.csv");
        List<String> lines = new ArrayList<>();

        for (Expense e : expenses) {
            String line = e.getId() + "," + e.getDate() + "," + e.getAmount() + "," + e.getCategory() + ","
                    + e.getDescription();

            lines.add(line);
        }

        try {
            Files.write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Expenses Saved Successfully");
        } catch (IOException e) {
            System.out.println("Error Saving File: " + e.getMessage());
        }

    }

    public void loadFromFile() {
        Path path = Paths.get("expenses.csv");

        if (!Files.exists(path)) {
            System.out.println("No Previous Data Found. Starting Fresh.");
            return;
        }

        try {
            List<String> lines = Files.readAllLines(path);

            int maxId = 0;

            for (String line : lines) {
                if (line.trim().isEmpty())
                    continue;

                String[] parts = line.split(",");

                if (parts.length < 5)
                    continue;

                int id = Integer.parseInt(parts[0].trim());
                LocalDate date = LocalDate.parse(parts[1].trim());
                double amount = Double.parseDouble(parts[2].trim());
                String category = parts[3].trim();
                String description = parts[4].trim();

                Expense expense = new Expense();
                expense.setId(id);
                expense.setDate(date);
                expense.setAmount(amount);
                expense.setCategory(category);
                expense.setDescription(description);

                expenses.add(expense);

                if (id > maxId) {
                    maxId = id;
                }
            }
            nextId = maxId + 1;

            System.out.println("Expenses Loaded Successfully");
        } catch (Exception e) {
            System.out.println("Error Loading File: " + e.getMessage());
        }

    }

    public void showTotalExpenses() {
        System.out.println("Total Expenses: " + totalExpenses);
    }
}
