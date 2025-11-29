package com.abhayit;

public class SingletonLazy {
    
    
    private static SingletonLazy instance;  
    
    
    private SingletonLazy() {
        System.out.println("Using Lazy Instantiation");
    }
    
   
    public static SingletonLazy getInstance() {
        if (instance == null) {
            instance = new SingletonLazy();  
        }
        return instance;  
    }
}
