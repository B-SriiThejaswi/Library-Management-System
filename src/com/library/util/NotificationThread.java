package com.library.util;


public class NotificationThread extends Thread {


    @Override
    public void run() {
        try {
            Thread.sleep(3000);
            System.out.println("Reminder: Please return your issued book on time!");
        } catch (InterruptedException e) {
            System.out.println("Notification interrupted");
        }
    }
}