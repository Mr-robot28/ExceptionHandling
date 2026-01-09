package com.practicequestions_09_01;

public class VowelConsonant {
	 public static void main(String[] args) {
	        String str = "java";
	        int v = 0, c = 0;

	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);

	            if ("aeiou".indexOf(ch) != -1)
	                v++;
	            else
	                c++;
	        }
	        System.out.println("Vowels: " + v);
	        System.out.println("Consonants: " + c);
	    }
}