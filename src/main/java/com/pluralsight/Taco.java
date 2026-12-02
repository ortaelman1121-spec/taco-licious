package com.pluralsight;

import java.math.BigDecimal;
import java.time.Year;
import java.util.ArrayList;
import java.util.Locale;

public class Taco implements Product {
    //declare fileds
    private String shell;
    private String size;
    private ArrayList<Topping> toppings;
    private boolean covered;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;

    public Taco(String shell, String size) {
        //store custtomers selescted shell
        this.shell = shell;
        //store customers selected size
        this.size = size;
        //creating an empty list for the customers toppings
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
        //start wothout salsa and queso covering
        this.covered = false;
    }

    public void addTopping(Topping topping) {
        //add customers selected topping to the list
        toppings.add(topping);
    }

    public void addSauce(String sauce) {
        //store customers selected sauce
        sauces.add(sauce);
    }

    public void addSide(String side) {
        sides.add(side);
    }

    public void setCovered(boolean covered) {
        //storing customers decision
        this.covered = covered;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = switch (size.toLowerCase()) {
            case "single taco" -> new BigDecimal("3.50");
            case "3-taco plate" -> new BigDecimal("5.00");
            case "burrito" -> new BigDecimal("8.50");
            default -> BigDecimal.ZERO;
        };
        //visit every topping in the list
        for (Topping topping : toppings) {
            //add the current toppings price to the taco price
            price = price.add(topping.getPrice(size));
        }
        //return the total price of the customized taco
        return price;
    }

    @Override
    public String getDescription() {
        //create an empty description for the customers taco
        StringBuilder description = new StringBuilder();
        //add the customers selected taco size/method chaining!for size
        description.append("size: ").append(size).append("\n");
        //add shell
        description.append("shell: ").append(shell).append("\n");
        //add heading for the selected toppings
        description.append("Toppings:\n");
        //visit every selected topping
        for (Topping topping : toppings) {
            //add the current toppings name
            description.append("-").append(topping.getName());
            //checking if extra was requested
            if (topping.isExtra()) {
                description.append("(Extra)");
            }
            //move to the next line
            description.append("\n");
        }
        //display the selected sauces
        description.append("Sauces:\n");
        for (String sauce : sauces) {
            description.append("-").append(sauce).append("\n");
        }
        //displaying selected sides
        description.append("sides:\n");
        for (String side : sides) {
            description.append("-").append(side).append("\n");
        }
        //display whenever the taco is covered
        description.append("Covered:")
                .append(covered ? "yes" : "no")
                .append("\n");
        //display the total price of the customized taco
        description.append("Total: $").append(getPrice()).append("\n");
        //return the completed description as a string, so i use .toString(
        return description.toString();
    }

}
