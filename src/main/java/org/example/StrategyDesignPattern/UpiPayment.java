package org.example.StrategyDesignPattern;

public class UpiPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("You pay "+ amount + " through upi");
    }
}
