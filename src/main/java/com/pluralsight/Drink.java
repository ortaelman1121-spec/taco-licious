package com.pluralsight;

import java.lang.management.GarbageCollectorMXBean;
import java.math.BigDecimal;
import java.util.Locale;

public class Drink implements Product {
    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    //getPrice method
    @Override
    public BigDecimal getPrice() {
        //determine the price based on the drink size
        BigDecimal price = switch (size.toLowerCase()) {
            case "small" -> new BigDecimal("2.00");
            case "medium" -> new BigDecimal("2.50");
            case "large" -> new BigDecimal("3.00");
            default -> BigDecimal.ZERO;
        };
        //return calculated drink price
        return price;
    }

    @Override
    public String getDescription() {
        //create a drink description
        String description = "size: " + size + "\n";
        description += "flavor: " + flavor + "\n";
        description += "Price: $" + getPrice() + "\n";
        //return the complete description
        return description;
    }
}
