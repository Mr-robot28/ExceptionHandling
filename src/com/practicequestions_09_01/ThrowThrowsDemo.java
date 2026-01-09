package com.practicequestions_09_01;

public class ThrowThrowsDemo {
	static void divide(int a, int b) throws ArithmeticException {
        if (b == 0)
            throw new ArithmeticException("Cannot divide by zero");
        System.out.println(a / b);
    }

    public static void main(String[] args) {
        divide(10, 0);
    }
    
}