package com.javabro;

import com.javabro.aopdemo.ShoppingCart;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args ) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext("com.javabro");
        ShoppingCart shoppingCart = (ShoppingCart)applicationContext.getBean("shoppingCart");
        shoppingCart.createOrder();
    }
}