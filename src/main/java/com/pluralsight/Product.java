package com.pluralsight;

import java.math.BigDecimal;

public interface Product {

    //every product must provide its price
    BigDecimal getPrice();

    //Requires every product to provide a description too
    String getDescription();


}
