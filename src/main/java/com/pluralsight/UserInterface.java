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
                case "1" -> addTaco();
                case "2" -> addDrink();
                case "3" -> addChipsAndSalsa();
                case "4" -> {
                    checkout();

                    //return to the home screen if the order is completed or canceled
                    if (currentOrder == null) {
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
        if (salsaType.isEmpty()) {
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
        if (currentOrder.isEmpty()) {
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
        switch (choice) {
            case "1" -> {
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

    private void addTaco() {

        //display the available shell options
        System.out.println("=========ADD TACO=======");
        System.out.println("1) Corn");
        System.out.println("2) Flour");
        System.out.println("3) Hard Shell");
        System.out.println("4) Bowl");
        System.out.println("Select your shell: ");

        String choice = scanner.nextLine().trim();

        //convert the selection into a shell type
        String shell = switch (choice) {
            case "1" -> "corn";
            case "2" -> "Flour";
            case "3" -> "Hard Shell";
            case "4" -> "Bowl";
            default -> "";
        };

        //prevent invalid shell selections
        if (shell.isEmpty()) {
            System.out.println("Invalid shell selection.");
            return;
        }
        //display taco sizes and base prices
        System.out.println("1) Single Taco - $3.50");
        System.out.println("2) 3-Taco Plate - $5.00");
        System.out.println("3) Burrito - $8.50");
        System.out.print("Select your size: ");

        choice = scanner.nextLine().trim();

        //convert the selection into a taco size
        String size = switch (choice) {
            case "1" -> "Single Taco";
            case "2" -> "3-Taco Plate";
            case "3" -> "Burrito";
            default -> "";
        };

        //prevent invalid size selections
        if (size.isEmpty()) {
            System.out.println("Invalid taco size.");
            return;
        }
        //create the taco using the customers selections
        Taco taco = new Taco(shell, size);
        //ask the customer to select their MEATS
        System.out.println("===== SELECT MEATS =====");

        addPaidTopping(taco, "Carne Asada", "Meat");
        addPaidTopping(taco, "Al Pastor", "Meat");
        addPaidTopping(taco, "Carnitas", "Meat");
        addPaidTopping(taco, "Pollo", "Meat");
        addPaidTopping(taco, "Chorizo", "Meat");
        addPaidTopping(taco, "Pescado", "Meat");

        //ask customer to select their cheeses
        System.out.println("===== SELECT CHEESES =====");

        addPaidTopping(taco, "Queso Fresco", "Cheese");
        addPaidTopping(taco, "Oaxaca", "Cheese");
        addPaidTopping(taco, "Cotija", "Cheese");
        addPaidTopping(taco, "Cheddar", "Cheese");

        //ask custo to select regular toppings
        System.out.println("===== SELECT TOPPINGS =====");

        addPaidTopping(taco, "Lettuce", "Regular");
        addPaidTopping(taco, "Cilantro", "Regular");
        addPaidTopping(taco, "Onions", "Regular");
        addPaidTopping(taco, "Tomatoes", "Regular");
        addPaidTopping(taco, "Jalapeños", "Regular");
        addPaidTopping(taco, "Radishes", "Regular");
        addPaidTopping(taco, "Pico de Gallo", "Regular");
        addPaidTopping(taco, "Guacamole", "Regular");

        String[] sauces = {"Salsa Verde", "Salsa Roja",
                "Chipotle", "Habanero", "Extra Hot"};

        //ask about each available sauce
        for (String sauce : sauces) {
            System.out.print("Add " + sauce + "? (y/n): ");

            if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                taco.addSauce(sauce);
            }
        }
        //display available sides
        System.out.println("=========SELECT SIDES========");

        String[] sides = {"lime wedges", "crema"};

        for (String side : sides) {
            System.out.println("Add " + side + "? (y/n): ");

            if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                taco.addSide(side);
            }
        }
        //ask again if custo wants the taco covered
        System.out.println("Covered in salsa and queso? (y/n: ");

        boolean covered = scanner.nextLine().trim().equalsIgnoreCase("y");

        taco.setCovered(covered);

        //add the completed taco to the order
        currentOrder.addProduct(taco);

        System.out.println("Taco added successfully!!!");
    }

    private void addPaidTopping(Taco taco, String name, String category) {

        //ask whether the customer wants this topping
        System.out.println("Add " + name + "? (y/n): ");

        String choice = scanner.nextLine().trim();

        if (choice.equalsIgnoreCase("y")) {

            //add the selected topping to the taco
            taco.addTopping(new Topping(name, category, false));

            //ask if the customer wants an extra portion
            System.out.println("Extra " + name + "? (y/n: ");
            String extraChoice = scanner.nextLine().trim();

            if (extraChoice.equalsIgnoreCase("y")) {

                //add an extra portion of the selected topping
                taco.addTopping(new Topping(name, category, true));
            }
        }
    }
}

