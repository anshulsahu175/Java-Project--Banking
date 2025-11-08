package com.seed.bms.client;

import com.seed.bms.model.*;
import com.seed.bms.service.*;
import com.seed.bms.client.*;
import com.seed.bms.impl.*;
import java.util.*;

public class Bank {
    static Account currentCustomer;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rbi bank = new Sbi2(); 

        while (true) {
            System.out.println("\n============================");
            System.out.println("Welcome to State Bank of India");
            System.out.println("Select one of the options below:");
            System.out.println("1. Create New Account");
            System.out.println("2. Display Customer Details");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter your Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter your Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter your Mobile Number: ");
                    long mobile = sc.nextLong();

                    System.out.print("Enter your Aadhaar Number: ");
                    long aadhaar = sc.nextLong();

                    System.out.print("Enter Initial Deposit Amount: ");
                    double balance = sc.nextDouble();

                    currentCustomer = bank.createAccount(name, gender, age, mobile, aadhaar, balance);
                    System.out.println(" Account created successfully!");
                    break;

                case 2:
                    if (currentCustomer != null) {
                        bank.displayDetails(currentCustomer);
                    } else {
                        System.out.println(" Please create an account first!");
                    }
                    break;

                case 3:
                    if (currentCustomer != null) {
                        System.out.print("Enter deposit amount: ");
                        double depAmount = sc.nextDouble();
                        bank.depositMoney(currentCustomer, depAmount);
                    } else {
                        System.out.println(" Please create an account first!");
                    }
                    break;

                case 4:
                    if (currentCustomer != null) {
                        System.out.print("Enter withdraw amount: ");
                        double withAmount = sc.nextDouble();
                        bank.withdrawMoney(currentCustomer, withAmount);
                    } else {
                        System.out.println(" Please create an account first!");
                    }
                    break;

                case 5:
                    if (currentCustomer != null) {
                        bank.checkBalance(currentCustomer);
                    } else {
                        System.out.println(" Please create an account first!");
                    }
                    break;

                case 6:
                    System.out.println(" Thank you for banking with us!");
                    System.exit(0);

                default:
                    System.out.println(" Invalid choice! Please try again.");
            }
        }
    }
}
