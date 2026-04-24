public class Main {

    public static void main(String[] args) {

        CarFactory factory = new CarFactory();

        // ─── Test 1: Gas Car ─────────────────────────────────────────────────
        System.out.println("=== Gas Car Test ===");
        Car gasCar = factory.createCar(CarFactory.EngineType.GAS);
        gasCar.start();
        gasCar.accelerate();   // 0 -> 20
        gasCar.accelerate();   // 20 -> 40
        gasCar.brake();        // 40 -> 20
        gasCar.brake();        // 20 -> 0
        gasCar.stop();

        // ─── Test 2: Electric Car ────────────────────────────────────────────
        System.out.println("\n=== Electric Car Test ===");
        Car electricCar = factory.createCar(CarFactory.EngineType.ELECTRIC);
        electricCar.start();
        electricCar.accelerate();  // 0 -> 20
        electricCar.accelerate();  // 20 -> 40
        electricCar.brake();       // 40 -> 20
        electricCar.brake();       // 20 -> 0
        electricCar.stop();

        // ─── Test 3: Hybrid Car (engine switch at 50) ────────────────────────
        System.out.println("\n=== Hybrid Car Test ===");
        Car hybridCar = factory.createCar(CarFactory.EngineType.HYBRID);
        hybridCar.start();
        hybridCar.accelerate();   // 0  -> 20  (electric)
        hybridCar.accelerate();   // 20 -> 40  (electric)
        hybridCar.accelerate();   // 40 -> 60  (switches to gas at 50)
        hybridCar.brake();        // 60 -> 40  (switches back to electric at 49)
        hybridCar.brake();        // 40 -> 20
        hybridCar.brake();        // 20 -> 0
        hybridCar.stop();

        // ─── Test 4: Engine Replacement ──────────────────────────────────────
        System.out.println("\n=== Engine Replacement Test ===");
        Car replaceableCar = factory.createCar(CarFactory.EngineType.GAS);
        replaceableCar.start();
        replaceableCar.accelerate();  // 0 -> 20
        replaceableCar.brake();       // 20 -> 0
        replaceableCar.stop();

        factory.replaceEngine(replaceableCar, CarFactory.EngineType.HYBRID);
        replaceableCar.start();
        replaceableCar.accelerate();  // 0 -> 20 (electric)
        replaceableCar.accelerate();  // 20 -> 40 (electric)
        replaceableCar.accelerate();  // 40 -> 60 (gas kicks in)
        replaceableCar.brake();       // 60 -> 40
        replaceableCar.brake();       // 40 -> 20
        replaceableCar.brake();       // 20 -> 0
        replaceableCar.stop();

        // ─── Test 5: Guard conditions ────────────────────────────────────────
        System.out.println("\n=== Guard Condition Tests ===");
        Car guardCar = factory.createCar(CarFactory.EngineType.GAS);
        guardCar.stop();          // not running
        guardCar.accelerate();    // not running
        guardCar.start();
        guardCar.start();         // already running
        guardCar.accelerate();    // 0 -> 20
        guardCar.stop();          // speed != 0, should refuse
        guardCar.brake();         // 20 -> 0
        guardCar.stop();          // ok
    }
}
