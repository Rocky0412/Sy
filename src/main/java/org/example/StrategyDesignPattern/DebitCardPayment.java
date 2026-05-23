package org.example.StrategyDesignPattern;

public class DebitCardPayment implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("You pay "+ amount + "through DebitCardPayment");
    }
}
