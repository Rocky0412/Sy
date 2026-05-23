package org.example;

import org.example.FactoryDesignPattern.FactoryMethod.EmailNotification;
import org.example.FactoryDesignPattern.FactoryMethod.Notification;
import org.example.FactoryDesignPattern.FactoryMethod.TeamFactory;
import org.example.FactoryDesignPattern.SimpleFactory.Button;
import org.example.FactoryDesignPattern.SimpleFactory.MacButtonFactory;
import org.example.FactoryDesignPattern.SimpleFactory.WindowButtonFactory;
import org.example.StrategyDesignPattern.DebitCardPayment;
import org.example.StrategyDesignPattern.PaymentStrategy;
import org.example.StrategyDesignPattern.UpiPayment;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        // Strategy Design Patter

        PaymentStrategy paymentStrategy = new UpiPayment();
        paymentStrategy.pay(100);
        PaymentStrategy paymentStrategy2 = new DebitCardPayment();
        paymentStrategy2.pay(200);
        Button windowbutton = new WindowButtonFactory().createButton();
        windowbutton.excute();
        Button MacButton = new MacButtonFactory().createButton();
        MacButton.excute();

        Notification notification = new TeamFactory().createNotification();
        notification.sendNotification();
    }
}
