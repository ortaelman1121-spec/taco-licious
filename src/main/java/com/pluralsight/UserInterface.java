package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    //reads info typed by the cashier
    private Scanner scanner;

    //stores the customers current shopping cart
    private Order currentOrder;

    //hnadles saving customer receipts
    private ReceiptFileManager receiptFileManager;

    public UserInterface() {
        //prepares to receives keyboard input
        this.scanner = new Scanner(System.in);

        //no customr order has started yet
        this.currentOrder = null;

        //prepare our receipt-saving tool
        this.receiptFileManager = new ReceiptFileManager();
    }

    public void display() {
        //start the application by displaying the home menu
        homeScreen();
    }

    private void homeScreen() {
        while (true) {

            //display the home menu
            System.out.println("====================================");
            System.out.println("    WELCOME TO TACO-LICIOUS");
            System.out.println("1) new order");
            System.out.println("0) Exit");
            System.out.println("Enter your selection: ");
            //read the cashiers selection
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    //create a new customer order
                    currentOrder = new Order();

                    //display the order menu
                    orderScreen();
                }

                case "0" -> {
                    System.out.println("Thank you for visiting TACO-LICIOUS!");
                    return;
                }

                default -> System.out.println("Invalid selection.");
            }
        }
    }

    private void orderScreen() {
        while (true) {
            //display the order menu
            System.out.println("========ORDER SCREEN======");
            System.out.println("1) add Taco");
            System.out.println("2) add Drink");
            System.out.println("3) add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.println("Enter your selection");
            //read the cashiers selection
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Adding taco");
                case "2" -> System.out.println("Adding Drink");
                case "3" -> System.out.println("Adding Chips & Salsa");
                case "4" -> System.out.println("Checkout");
                case "0" -> {
                    //discard the customers current order
                    currentOrder = null;

                    System.out.println("Order canceled.");
                    return;
                }
                default -> System.out.println("Invalid selection.");
            }
        }
    }
}
