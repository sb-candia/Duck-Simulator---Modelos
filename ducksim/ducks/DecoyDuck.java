package ducksim.ducks;

import ducksim.behaviors.MuteQuack;
import ducksim.behaviors.FlyNoWay;

public class DecoyDuck extends Duck {

    public DecoyDuck() {
        quackBehavior = new MuteQuack();
        flyBehavior = new FlyNoWay();
    }

    public void display() {
        System.out.println("Soy un pato señuelo (de madera)");
    }
}
