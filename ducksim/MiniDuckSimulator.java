package ducksim;

import ducksim.ducks.Duck;
import ducksim.ducks.MallardDuck;
import ducksim.ducks.RubberDuck;
import ducksim.ducks.DecoyDuck;
import ducksim.behaviors.FlyRocketPowered;

public class MiniDuckSimulator {

    public static void main(String[] args) {

        Duck mallard = new MallardDuck();
        System.out.println("--- MallardDuck ---");
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        Duck rubber = new RubberDuck();
        System.out.println("\n--- RubberDuck ---");
        rubber.display();
        rubber.performQuack();
        rubber.performFly();

        Duck decoy = new DecoyDuck();
        System.out.println("\n--- DecoyDuck ---");
        decoy.display();
        decoy.performQuack();
        decoy.performFly();

        System.out.println("\n--- Cambiando el comportamiento del DecoyDuck ---");
        System.out.print("Comportamiento original: ");
        decoy.performFly();

        decoy.setFlyBehavior(new FlyRocketPowered());

        System.out.print("Nuevo comportamiento: ");
        decoy.performFly();
    }
}
