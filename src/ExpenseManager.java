import java.util.ArrayList;
import java.io.*;

public class ExpenseManager {

    private ArrayList<Expense> expenses = new ArrayList<>();
    private final String fileName = "expenses.txt";

    // Add expense
    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveToFile();
        System.out.println("Expense added successfully!");
    }

    // View all expenses
    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n--- All Expenses ---");

        for (int i = 0; i < expenses.size(); i++) {
            System.out.print((i + 1) + ". ");
            expenses.get(i).displayExpense();
        }
    }

    // Calculate total expense
    public void showTotalExpense() {
        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        System.out.println("Total Expense: Rs." + total);
    }

    // Delete expense
    public void deleteExpense(int index) {
        if (index >= 0 && index < expenses.size()) {
            expenses.remove(index);
            saveToFile();
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Invalid expense number.");
        }
    }

    // Search expense by category
    public void searchExpense(String category) {

        boolean found = false;

        System.out.println("\n--- Search Results ---");

        for (Expense expense : expenses) {

            if (expense.getCategory().equalsIgnoreCase(category)) {
                expense.displayExpense();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expense found for category: " + category);
        }
    }

    // Save expenses to file
    private void saveToFile() {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (Expense expense : expenses) {

                writer.println(
                    expense.getCategory() + "," +
                    expense.getAmount() + "," +
                    expense.getDate()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving expenses.");
        }
    }

    // Load expenses from file
    public void loadFromFile() {

        File file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    String category = data[0];
                    double amount = Double.parseDouble(data[1]);
                    String date = data[2];

                    expenses.add(
                        new Expense(category, amount, date)
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading expenses.");
        }
    }
}