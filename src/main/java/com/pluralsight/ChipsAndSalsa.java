package com.pluralsight;

import java.math.BigDecimal;

public class ChipsAndSalsa implements Product {
    private String salsaType;

    public ChipsAndSalsa(String salsaType) {
        //store the customers selected salsa
        this.salsaType = salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        //chips and salsa always cost 1.50$
        return new BigDecimal("1.50");
    }

    @Override
    public String getDescription() {
        //display the customers selected salsa
        String description = "Chips & Salsa\n";
        description += "Salsa: " + salsaType + "\n";
        description += "Price: $" + getPrice() + "\n";
        return description;
    }


}
