package com.abhayit;

public class Test {
	 public static void main(String[] args) {
		 SingletonEager obj1 = SingletonEager.getInstance();
		 SingletonEager obj2 = SingletonEager.getInstance();
		 
		 SingletonLazy obj3 = SingletonLazy.getInstance();
		 SingletonLazy obj4 = SingletonLazy.getInstance();

	        System.out.println("Are both objects same? " + (obj1 == obj2));
    }
}
