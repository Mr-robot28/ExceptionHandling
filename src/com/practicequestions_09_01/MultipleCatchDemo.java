package com.practicequestions_09_01;

public class MultipleCatchDemo {
	 public static void main(String[] args) {
	        try {
	            int arr[] = new int[5];
	            arr[10] = 20;
	        } catch (ArithmeticException e) {
	            System.out.println("Arithmetic Exception");
	        } catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Array Index Out Of Bounds");
	        } catch (Exception e) {
	            System.out.println("Generic Exception");
	        }
	    }
}