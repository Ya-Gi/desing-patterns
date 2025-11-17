package org.example;

public class Hunter extends LyingDuck {
    public Hunter() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }

    @Override
    public void display() {
        System.out.println("I’m a real Duck Hunter");
    }
}
