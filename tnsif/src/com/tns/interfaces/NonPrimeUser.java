package com.tns.interfaces;

public class NonPrimeUser implements Amazon {

    @Override
    public void welcome() {
        System.out.println("Welcome Suma, a Non-Prime Member!");
    }

    @Override
    public void thankyou() {
        System.out.println("Thank You Suma, a Non-Prime Member!");
    }

    @Override
    public void servicecharge() {
        System.out.println("Service charge applied: ₹100 for Non-Prime User.");
    }
}
