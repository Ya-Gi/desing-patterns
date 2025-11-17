package org.example;

public class RedHeadDuck extends Duck {
    public RedHeadDuck() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }
     public void display(){
        System.out.println("RedHeadDuck");
    }

}
