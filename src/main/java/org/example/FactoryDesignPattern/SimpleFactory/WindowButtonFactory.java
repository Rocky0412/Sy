package org.example.FactoryDesignPattern.SimpleFactory;

public class WindowButtonFactory implements ButtonFactory {
    @Override
    public Button createButton() {
        return new WindowButton();
    }
}
