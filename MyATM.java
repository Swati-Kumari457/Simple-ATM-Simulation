import java.util.Scanner;

public class MyATM {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double balance = 5000.0;
            int choice;
            String[] history = new String[100];
            int hIndex = 0;

            System.out.println("Welcome to Swati Bank ATM!");
            do {
                System.out.println("\n--- ATM Menu ---");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                while (!scanner.hasNextInt()) {
                    System.out.print("Invalid input! Enter 1-5: ");
                    scanner.next();
                }
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        System.out.printf("Your current balance: ₹%.2f%n", balance);
                        break;

                    case 2:
                        System.out.print("Enter amount to deposit: ₹");
                        double deposit = scanner.nextDouble();
                        if (deposit > 0) {
                            balance += deposit;
                            history[hIndex++] = "Deposited: ₹" + deposit;
                            System.out.printf("₹%.2f deposited successfully!%n", deposit);
                        } else {
                            System.out.println("Invalid deposit amount!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter amount to withdraw: ₹");
                        double withdraw = scanner.nextDouble();
                        if (withdraw > 0 && withdraw <= balance) {
                            balance -= withdraw;
                            history[hIndex++] = "Withdrawn: ₹" + withdraw;
                            System.out.printf("₹%.2f withdrawn successfully!%n", withdraw);
                        } else if (withdraw > balance) {
                            System.out.println("Insufficient balance!");
                        } else {
                            System.out.println("Invalid withdrawal amount!");
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Transaction History ---");
                        if (hIndex == 0) {
                            System.out.println("No transactions yet.");
                        } else {
                            for (int i = 0; i < hIndex; i++) {
                                System.out.println(history[i]);
                            }
                        }
                        break;

                    case 5:
                        System.out.println("Thank you for using Swati Bank ATM. Have a nice day!");
                        break;

                    default:
                        System.out.println("Please select a valid option (1-5).");
                }

            } while (choice != 5);
        }
    }
}

