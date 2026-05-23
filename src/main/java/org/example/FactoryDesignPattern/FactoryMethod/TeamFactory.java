package org.example.FactoryDesignPattern.FactoryMethod;

public class TeamFactory implements Factory{
    @Override
    public Notification createNotification() {
        return new TeamNotiification();
    }
}
