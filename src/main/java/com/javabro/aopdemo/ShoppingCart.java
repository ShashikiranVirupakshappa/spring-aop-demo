package com.javabro.aopdemo;

import org.springframework.stereotype.Component;

@Component
public class ShoppingCart {

    public void createOrder() {
        System.out.println("creating the order to buy the products");
    }
}
