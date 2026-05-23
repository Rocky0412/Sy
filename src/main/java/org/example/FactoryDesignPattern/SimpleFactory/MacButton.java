package org.example.FactoryDesignPattern.SimpleFactory;

public class MacButton implements Button {
    @Override
    public void excute() {
        System.out.println("MacButton.excute");
    }
}
