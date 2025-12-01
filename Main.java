package Personal_Expense_Tracker;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager expenseManager = new ExpenseManager();

        expenseManager.loadFromFile();

        while (true) {
            System.out.println("======= Welcome To Personal Expense Tracker=======");
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Search By Category");
            System.out.println("4. Search By Date");
            System.out.println("5. Search By Amount Range");
            System.out.println("6. Delete Expense");
            System.out.println("7. Show Total Expenses");
            System.out.println("8. Save & Exit");

            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter Expense Amount: ");
                    double eAmount = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter Expense Category: ");
                    String eCategory = sc.nextLine();
                    System.out.print("Enter Expense Description: ");
                    String eDescription = sc.nextLine();

                    expenseManager.addExpense(eAmount, eCategory, eDescription);
                    break;
                case 2:
                    expenseManager.viewExpenses();
                    break;
                case 3:
                    System.out.print("Enter Category: ");
                    String eSearchCategory = sc.nextLine();
                    expenseManager.searchByCategory(eSearchCategory);
                    break;
                case 4:
                    System.out.print("Enter Date (yyyy-mm-dd): ");
                    LocalDate localSearchDate = LocalDate.parse(sc.nextLine());
                    expenseManager.searchByDate(localSearchDate);
                    break;
                case 5:
                    System.out.print("Enter Minimum Amount: ");
                    double min = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter Maximum Amount: ");
                    double max = Double.parseDouble(sc.nextLine());
                    expenseManager.searchByAmountRange(min, max);
                    break;
                case 6:
                    System.out.print("Enter Id To Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    expenseManager.deleteExpense(deleteId);
                    break;
                case 7:
                    expenseManager.showTotalExpenses();
                    break;
                case 8:
                    expenseManager.saveToFile();
                    System.out.println("Good Bye!");
                    System.exit(0);
                    return;
                default:
                    System.out.println("Invalid Choice. Please select 1-7.");
            }
        }
    }
}
