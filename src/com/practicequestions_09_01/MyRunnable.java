package com.practicequestions_09_01;

public class MyRunnable implements Runnable{
	public void run() {
        System.out.println("Runnable thread running");
    }

    public static void main(String[] args) {
        Thread t = new Thread(new MyRunnable());
        t.start();
    }
}