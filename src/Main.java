import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("=== ATM Simulation (Java) ===");
        System.out.println("Demo logins:");
        System.out.println(" - user1 / 1234");
        System.out.println(" - user2 / 5678");
        System.out.println();

        Account account = login(in, bank);
        if (account == null) {
            System.out.println("Too many failed attempts. Goodbye!");
            return;
        }

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) Check Balance");
            System.out.println("2) Deposit");
            System.out.println("3) Withdraw");
            System.out.println("4) Exit");

            int choice = readInt(in, "Choose (1-4): ");

            if (choice == 1) {
                System.out.printf(Locale.ROOT, "Balance: $%.2f%n", account.getBalance());

            } else if (choice == 2) {
                double amount = readDouble(in, "Enter deposit amount: ");
                if (account.deposit(amount)) {
                    System.out.println("Deposited.");
                    System.out.printf(Locale.ROOT, "New Balance: $%.2f%n", account.getBalance());
                } else {
                    System.out.println("Invalid amount. Must be > 0.");
                }

            } else if (choice == 3) {
                double amount = readDouble(in, "Enter withdraw amount: ");
                if (account.withdraw(amount)) {
                    System.out.println("Withdrawn.");
                    System.out.printf(Locale.ROOT, "New Balance: $%.2f%n", account.getBalance());
                } else {
                    System.out.println("Invalid amount or insufficient funds.");
                }

            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid option.");
            }
        }

        in.close();
    }

    private static Account login(Scanner in, Bank bank) {
        for (int tries = 3; tries > 0; tries--) {
            String username = readNonEmpty(in, "Enter username: ");
            int pin = readInt(in, "Enter PIN: ");

            Account account = bank.authenticate(username, pin);
            if (account != null) {
                System.out.println("Login successful!");
                return account;
            }

            System.out.println("Wrong username or PIN. Tries left: " + (tries - 1));
        }
        return null;
    }

    private static String readNonEmpty(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Please type something.");
        }
    }

    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number. Try again.");
            }
        }
    }

    private static double readDouble(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Try again.");
            }
        }
    }
}