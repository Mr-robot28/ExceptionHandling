package com.practicequestions_09_01;

public class ArithmeticExceptionDemo {
	 public static void main(String[] args) {
	        try {
	            int a = 10 / 0;
	        } catch (ArithmeticException e) {
	            System.out.println("Exception caught: Division by zero");
	        }
	    }
	}