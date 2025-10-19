package com.javabro.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before("execution(* com.javabro.aopdemo.ShoppingCart.createOrder())")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("Before Log - "+joinPoint.getSignature());
    }

    @After("execution(* com.javabro.aopdemo.ShoppingCart.createOrder())")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("After Log - "+joinPoint.getSignature());
    }

    @Around("execution(* com.javabro.aopdemo.ShoppingCart.createOrder())")
    public void logAfterCreateOrder(ProceedingJoinPoint proceedingJoinPoint) {
        try {
            System.out.println("Before Log Around Advice - CreateOrder");

            proceedingJoinPoint.proceed();

            System.out.println("After Log Around Advice - CreateOrder");
        }catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }


}
