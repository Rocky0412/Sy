package org.example.FactoryDesignPattern.FactoryMethod;

public class TeamNotiification implements Notification {
    @Override
    public void sendNotification() {
        System.out.println("Send team Notification");
    }
}
