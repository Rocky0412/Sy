package org.example.FactoryDesignPattern.SimpleFactory;

public class MacButtonFactory implements ButtonFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }
}
