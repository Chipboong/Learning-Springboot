package com.chip.learning;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Order {

    @JsonProperty
    private String customerName;

    private String productName;

    private int quantity;

    public Order(String customerName, String productName, int quantity) {
        this.customerName = customerName;
        this.productName = productName;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Order { \"customerName\" = " + customerName
                +", \n \"productName\" = "+ productName
                +", \n \"quantity\" = "+quantity
                + "}";
    }

}
