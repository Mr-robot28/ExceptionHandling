package com.practicequestions_09_01;

public class Student {
	Student() {
        System.out.println("Default constructor");
    }

    Student(int id) {
        System.out.println("Student ID: " + id);
    }

    public static void main(String[] args) {
        new Student();
        new Student(101);
    }
}