package com.practicequestions_09_01;

public class StartRunDemo extends Thread {
	public void run() {
        System.out.println("Thread executed");
    }

    public static void main(String[] args) {
        StartRunDemo t = new StartRunDemo();
        t.start(); 
        t.run();  
}
}