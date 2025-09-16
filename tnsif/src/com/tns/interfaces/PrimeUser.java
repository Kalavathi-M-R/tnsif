package com.tns.interfaces;

public class PrimeUser implements Amazon {

    @Override
    public void welcome() {
        System.out.println("Welcome Suma, a Prime Member!");
    }

    @Override
    public void thankyou() {
        System.out.println("Thank You Suma, a Prime Member!");
    }

    // No service charge for Prime users (default method is empty)
}
