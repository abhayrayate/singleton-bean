package com.abhayit;

public class SingletonEager {

    
    private static final SingletonEager instance = new SingletonEager();

   
    private SingletonEager() {
        System.out.println("Using Eager Instantiation");
    }

    
    public static SingletonEager getInstance() {
        return instance;
    }
}
