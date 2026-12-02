import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String description;
    String paidBy;
    double amount;

    Expense(String description, String paidBy, double amount) {
        this.description = description;
        this.paidBy = paidBy;
        this.amount = amount;
    }

    void display() {
        System.out.printf(
            "%s | Paid by: %s | Rs. %.2f%n",
            description, paidBy, amount
        );
    }
}

public class Main {

    static ArrayList<String> members = new ArrayList<>();
    static ArrayList<Expense> expenses = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static void addMember() {
        System.out.print("Enter member name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        if (members.contains(name)) {
            System.out.println("Member already exists!");
            return;
        }

        members.add(name);
        System.out.println("Member added successfully!");
    }

    static void addExpense() {
        if (members.isEmpty()) {
            System.out.println("Add members first!");
            return;
        }

        System.out.print("Enter expense description: ");
        String description = sc.nextLine().trim();

        if (description.isEmpty()) {
            System.out.println("Description cannot be empty!");
            return;
        }

        System.out.print("Enter payer name: ");
        String payer = sc.nextLine().trim();

        if (!members.contains(payer)) {
            System.out.println("Member not found!");
            return;
        }

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (amount <= 0) {
            System.out.println("Amount must be positive!");
            return;
        }

        expenses.add(new Expense(description, payer, amount));

        System.out.println("Expense added successfully!");
    }

    static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses available.");
            return;
        }

        System.out.println("\n--- EXPENSE HISTORY ---");

        for (Expense expense : expenses) {
            expense.display();
        }
    }

    static void calculateSplit() {
        if (members.isEmpty()) {
            System.out.println("No members available!");
            return;
        }

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.amount;
        }

        double share = total / members.size();

        System.out.println("\n===== EXPENSE SUMMARY =====");
        System.out.printf("Total Expense: Rs. %.2f%n", total);
        System.out.println("Members: " + members.size());
        System.out.printf("Each Member Share: Rs. %.2f%n", share);

        for (String member : members) {
            double paid = 0;

            for (Expense expense : expenses) {
                if (expense.paidBy.equals(member)) {
                    paid += expense.amount;
                }
            }

            double balance = paid - share;

            if (balance > 0.001) {
                System.out.printf(
                    "%s should receive Rs. %.2f%n",
                    member, balance
                );
            } else if (balance < -0.001) {
                System.out.printf(
                    "%s should pay Rs. %.2f%n",
                    member, -balance
                );
            } else {
                System.out.println(member + " is settled.");
            }
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== GROUP EXPENSE SPLITTER =====");
            System.out.println("1. Add Member");
            System.out.println("2. Add Expense");
            System.out.println("3. View Expenses");
            System.out.println("4. Calculate Split");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addMember();
                    break;

                case 2:
                    addExpense();
                    break;

                case 3:
                    viewExpenses();
                    break;

                case 4:
                    calculateSplit();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
