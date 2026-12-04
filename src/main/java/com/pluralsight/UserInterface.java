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
            //display the customers current order
            if (currentOrder.isEmpty()) {
                System.out.println("Your order is empty ;(");
            } else {
                System.out.println(currentOrder.getDescription());
            }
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
                case "2" -> addDrink();
                case "3" -> addChipsAndSalsa();
                case "4" -> {
                    checkout();

                    //return to the home screen if the order is completed or canceled
                    if (currentOrder == null){
                        return;
                    }
                }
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

    private void addDrink() {

        //ask the customer to select
        System.out.println("====ADD DRINK");
        System.out.println("1) Small - $2.00");
        System.out.println("2) Medium - $2.50");
        System.out.println("3) Large - $3.00");
        System.out.println("Select a size: ");

        String choice = scanner.nextLine().trim();

        //covert the selection into a drink size
        String size = switch (choice) {
            case "1" -> "Small";
            case "2" -> "Medium";
            case "3" -> "Large";
            default -> "";
        };

        //prevent invalid drink sizes
        if (size.isEmpty()) {
            System.out.println("Invalid drink size.");
            return;
        }
        //ask the customer for their preferred flavor
        System.out.println("Enter drink flavor: ");
        String flavor = scanner.nextLine().trim();

        //create the customers selected drink
        Drink drink = new Drink(size, flavor);

        //add the drink to the customers order
        currentOrder.addProduct(drink);

        //confirm that the drink was added
        System.out.println("Drink added successfully!!");
    }

    //display the available salsa options
    private void addChipsAndSalsa() {

        System.out.println("===== CHIPS & SALSA =====");
        System.out.println("1) Salsa Verde");
        System.out.println("2) Salsa Roja");
        System.out.println("3) Chipotle");
        System.out.println("4) Habanero");
        System.out.println("5) Extra Hot");
        System.out.print("Select your salsa: ");

        String choice = scanner.nextLine().trim();
        //convert the cashiers selection into a salsa type
        String salsaType = switch (choice) {
            case "1" -> "Salsa Verde";
            case "2" -> "Salsa Roja";
            case "3" -> "Chipotle";
            case "4" -> "Habanero";
            case "5" -> "Extra Hot";
            default -> "";
        };
        //prevent invalid selections
        if (salsaType.isEmpty()){
            System.out.println("Invalid salsa selection.");
            return;
        }
        //create the customers selected chips and salsa
        ChipsAndSalsa chips = new ChipsAndSalsa(salsaType);
        //add chips and salsa to the customers order
        currentOrder.addProduct(chips);

        System.out.println("Chips & salsa added successfully!!");
    }
    private void checkout() {

        //prevent customers from checking out with an empty order
        if (currentOrder.isEmpty()){
            System.out.println("Cannot checkout with an empty order.");
            return;
        }
        //display the customers final order
        System.out.println("=======CHECKOUT=====");
        System.out.println(currentOrder.getDescription());

        //ask the cashier to confirm or cancel
        System.out.println("1) confirm Order");
        System.out.println("0) Cancel Order");
        System.out.println("Enter your selection: ");

        String choice = scanner.nextLine().trim();
        switch (choice){
            case "1" ->{
                //save the completed order as a receipt
                receiptFileManager.saveReceipt(currentOrder);

                //clear the customers order
                currentOrder = null;
            }
            case "0" -> {
                //discard the order without saving a receipt
                currentOrder = null;
                System.out.println("Order Canceled");
            }
            default -> System.out.println("Invalid selection");
        }
    }
}

