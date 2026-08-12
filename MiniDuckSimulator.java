public class MiniDuckSimulator {

    public static void main(String[] args) {

        System.out.println("=== MallardDuck ===");
        MallardDuck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        System.out.println("\n=== RubberDuck ===");
        RubberDuck rubber = new RubberDuck();
        rubber.display();
        rubber.performQuack();
        rubber.performFly();

        System.out.println("\n=== DecoyDuck ===");
        DecoyDuck decoy = new DecoyDuck();
        decoy.display();
        decoy.performQuack();
        decoy.performFly();

        
        System.out.println("\n=== DecoyDuck con FlyRocketPowered (cambio en tiempo de ejecucion) ===");
        decoy.setFlyBehavior(new FlyRocketPowered());
        decoy.performFly();
    }
}
