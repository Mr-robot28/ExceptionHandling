package com.practicequestions_09_01;

public class Child extends Parent{
	Child() {
        System.out.println("Child constructor");
    }

    public static void main(String[] args) {
        new Child();
    }
}