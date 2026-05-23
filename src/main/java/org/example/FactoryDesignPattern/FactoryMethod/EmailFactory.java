package org.example.FactoryDesignPattern.FactoryMethod;

public class EmailFactory implements Factory {
    @Override
    public Notification createNotification(){
        return new EmailNotification();
    }
}
