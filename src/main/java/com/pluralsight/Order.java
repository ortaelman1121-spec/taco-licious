package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    //declare fields, stores all the products a customer orders
    private ArrayList<Product> products;

    public Order() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        //add the customers selected product to the order
        products.add(product);
    }

    public BigDecimal getTotal() {
        //start the order total at zero
        BigDecimal total = BigDecimal.ZERO;

        //go through every product in the order
        for (Product product : products) {

            //add the current products price to the running total
            total = total.add(product.getPrice());
        }
        //return the final order total
        return total;
    }
    public String getDescription(){

        //store the descriptions of all ordered products
        StringBuilder description = new StringBuilder();

        //visit every product in the order
        for(Product product : products) {
            //add each products description to the receipt
            description.append(product.getDescription());
        }
        //add the final order to the receipt
        description.append("Order Total: $").append(getTotal());
        //return the completed receipt as a string/convert by using .toString();
        return description.toString();
    }
    public boolean isEmpty(){
        //check whether the customers order is empty
        return products.isEmpty();
    }

}
