package com.practicequestions_09_01;

public class FinallyExceptionDemo {
	public static void main(String[] args) {
        try {
            System.out.println("Inside try");
        } finally {
            int a = 10 / 0;
        }
    }
}