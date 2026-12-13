import java.util.*;
import java.io.*;

public class ATMSimulation {

    static double balance = 5000;
    static int correctPIN = 1234;

    static ArrayList<String> history = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            System.out.print("Enter your ATM PIN: ");
            int pin = sc.nextInt();

            if (pin != correctPIN) {
                System.out.println("Invalid PIN!");
                return;
            }

            System.out.println("Login Successful!");

            int choice;

            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Balance: Rs." + balance);
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();

                        if (deposit <= 0) {
                            System.out.println("Invalid amount!");
                        } else {
                            balance += deposit;
                            history.add("Deposited: Rs." + deposit);
                            saveData("Deposit: Rs." + deposit);
                            System.out.println("Amount Deposited Successfully!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter withdraw amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= 0) {
                            System.out.println("Invalid amount!");
                        } else if (withdraw > balance) {
                            System.out.println("Insufficient Balance!");
                        } else {
                            balance -= withdraw;
                            history.add("Withdrawn: Rs." + withdraw);
                            saveData("Withdraw: Rs." + withdraw);
                            System.out.println("Please Collect Your Cash!");
                        }
                        break;

                    case 4:
                        System.out.println("Transaction History:");

                        for (String transaction : history) {
                            System.out.println(transaction);
                        }
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 5);

        } catch (InputMismatchException e) {
            System.out.println("Invalid Input! Enter numbers only.");
        } finally {
            sc.close();
        }
    }

    static void saveData(String transaction) {

        try {
            FileWriter fw = new FileWriter("atm.txt", true);

            fw.write(transaction + "\n");

            fw.close();

        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }
}
