package com.practicequestions_09_01;

public class RunDirectDemo extends Thread{
	public void run() {
        System.out.println("Thread running");
    }

    public static void main(String[] args) {
        RunDirectDemo t = new RunDirectDemo();
        t.run(); 
    }
}