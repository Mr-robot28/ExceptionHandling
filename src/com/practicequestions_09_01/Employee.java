package com.practicequestions_09_01;

public class Employee {
	 Address address;

	    Employee(Address address) {
	        this.address = address;
	    }

	    void display() {
	        System.out.println("City: " + address.city);
	    }

	    public static void main(String[] args) {
	        Address a = new Address("Pune");
	        Employee e = new Employee(a);
	        e.display();
	    }
}