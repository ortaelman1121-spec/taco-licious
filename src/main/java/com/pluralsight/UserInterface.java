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
                System.out.println("New order started!");
            }

            case "0" -> {
                System.out.println("Thank you for visiting TACO-LICIOUS!");
            }

            default -> System.out.println("Invalid selection.");
        }
    }
}
