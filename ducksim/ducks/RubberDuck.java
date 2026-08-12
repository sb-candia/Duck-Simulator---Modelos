package ducksim.ducks;

import ducksim.behaviors.Squeak;
import ducksim.behaviors.FlyNoWay;

public class RubberDuck extends Duck {

    public RubberDuck() {
        quackBehavior = new Squeak();
        flyBehavior = new FlyNoWay();
    }

    public void display() {
        System.out.println("Soy un pato de goma");
    }
}
