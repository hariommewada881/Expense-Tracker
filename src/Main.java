import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        // Load saved expenses
        manager.loadFromFile();

        while (true) {

            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Show Total Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Search Expense");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            // Check whether choice is a number
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    // Add Expense
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    if (category.trim().isEmpty()) {
                        System.out.println("Category cannot be empty.");
                        break;
                    }

                    System.out.print("Enter amount: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        sc.nextLine();
                        break;
                    }

                    double amount = sc.nextDouble();
                    sc.nextLine();

                    if (amount <= 0) {
                        System.out.println("Amount must be greater than 0.");
                        break;
                    }

                    System.out.print("Enter date (DD-MM-YYYY): ");
                    String date = sc.nextLine();

                    if (date.trim().isEmpty()) {
                        System.out.println("Date cannot be empty.");
                        break;
                    }

                    Expense expense = new Expense(
                        category,
                        amount,
                        date
                    );

                    manager.addExpense(expense);
                    break;

                case 2:
                    // View Expenses
                    manager.viewExpenses();
                    break;

                case 3:
                    // Show Total
                    manager.showTotalExpense();
                    break;

                case 4:
                    // Delete Expense
                    manager.viewExpenses();

                    System.out.print("Enter expense number to delete: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid expense number!");
                        sc.nextLine();
                        break;
                    }

                    int number = sc.nextInt();
                    sc.nextLine();

                    manager.deleteExpense(number - 1);
                    break;

                case 5:
                    // Search Expense
                    System.out.print("Enter category to search: ");
                    String searchCategory = sc.nextLine();

                    if (searchCategory.trim().isEmpty()) {
                        System.out.println("Category cannot be empty.");
                        break;
                    }

                    manager.searchExpense(searchCategory);
                    break;

                case 6:
                    // Exit
                    System.out.println(
                        "Thank you for using Expense Tracker!"
                    );

                    sc.close();
                    return;

                default:
                    System.out.println(
                        "Invalid choice! Please enter 1-6."
                    );
            }
        }
    }
}