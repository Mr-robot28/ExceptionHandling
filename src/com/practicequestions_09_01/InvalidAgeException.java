package com.practicequestions_09_01;

public class InvalidAgeException extends Exception {
	InvalidAgeException(String msg) {
		super(msg);
	}
}

class AgeTest {
	static void checkAge(int age) throws InvalidAgeException {
		if (age < 18)
			throw new InvalidAgeException("Age is not valid");
		else
			System.out.println("Age is valid");
	}

	public static void main(String[] args) {
		try {
			checkAge(16);
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
	}
}