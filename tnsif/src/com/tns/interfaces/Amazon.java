package com.tns.interfaces;

public interface Amazon {
    void welcome();
    void thankyou();
    
    
    default void servicecharge() {
       
    }

   
    static void about() {
        System.out.println("Welcome to Amazon Shopping!");
    }
}
