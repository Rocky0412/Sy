package org.example.FactoryDesignPattern.SimpleFactory;

public class WindowButton implements Button {
    @Override
    public void excute() {
        System.out.println("WindowButton.excuted");
    }
}
