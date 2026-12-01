package com.pluralsight;

import jdk.jshell.spi.SPIResolutionException;

import java.math.BigDecimal;
import java.sql.DataTruncation;

public class Topping {
    //stores the name of the topping
    private String name;
    //store the type of topping
    private String category;
    //stores whether the customer wants extra topping
    private boolean extra;

    public Topping(String name, String category, boolean extra) {
        //save the incoming name into the objects name field
        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    //returns the stored name of the topping
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isExtra() {
        return extra;
    }

    public BigDecimal getPrice(String size) {
        BigDecimal price = BigDecimal.ZERO;


        if (category.equalsIgnoreCase("meat")) {
            if (size.equalsIgnoreCase("Single Taco")) {
                price = new BigDecimal("1.00");
            } else if (size.equalsIgnoreCase("3-Taco plate")) {
                price = new BigDecimal("2.00");
            } else if (size.equalsIgnoreCase("Burrito")) {
                price = new BigDecimal("3.00");
            }
            //check if customer wants extra meat
            if (extra) {
                //checkthe size to see determine the extra meat charge
                if (size.equalsIgnoreCase("single Taco")) {
                    //add $0.50 to the existing meat price
                    price = price.add(new BigDecimal("0.50"));
                } else if (size.equalsIgnoreCase("3-Taco Plate")) {
                    //add 1.00
                    price = price.add(new BigDecimal("1.00"));
                } else if (size.equalsIgnoreCase("Burrito")) {
                    //add 1.50
                    price = price.add(new BigDecimal("1.50"));
                }
            }
        } else if (category.equalsIgnoreCase("Cheese")) {
            //set the single Taco cheese price
            if (size.equalsIgnoreCase("Single Taco")) {
                price = new BigDecimal("0.75");
            } else if (size.equalsIgnoreCase("3-Taco Plate")) {
                price = new BigDecimal("1.50");
            } else if (size.equalsIgnoreCase("Burrito")) {
                price = new BigDecimal("2.25");
            }
            //check if extra cheese was requested
            if (extra) {
                if (size.equalsIgnoreCase("single Taco")) {
                    //add 0.30
                    price = price.add(new BigDecimal("0.30"));
                } else if (size.equalsIgnoreCase("3-Taco Plate")) {
                    //add 0.60
                    price = price.add(new BigDecimal("0.60"));
                } else if (size.equalsIgnoreCase("Burrito")) {
                    price = price.add(new BigDecimal("0.90"));
                }
            }
        }
        //return the calculated topping price
        return price;
    }
}