package com.javabro.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuthenticationAuthorizationAspect {


    @Pointcut("execution(* com.javabro.aopdemo.ShoppingCart.createOrder())")
    public void authenticatePointCut() {

    }

    @Pointcut("execution(* com.javabro.aopdemo.ShoppingCart.createOrder())")
    public void authorizationPointCut() {

    }


    @Before("authenticatePointCut() || authorizationPointCut()")
    public void authenticateAndAuthorize() {
        System.out.println("Authenticate & Authorize");
    }


}
