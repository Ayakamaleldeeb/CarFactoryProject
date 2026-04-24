public class CarFactory {

    public enum EngineType {
        GAS, ELECTRIC, HYBRID
    }

    public Car createCar(EngineType type) {
        Engine engine = buildEngine(type);
        System.out.println("[CarFactory] Created car with " + engine.getClass().getSimpleName());
        return new Car(engine);
    }

    public void replaceEngine(Car car, EngineType type) {
        Engine engine = buildEngine(type);
        car.setEngine(engine);
        System.out.println("[CarFactory] Replaced engine with " + engine.getClass().getSimpleName());
    }

    private Engine buildEngine(EngineType type) {
        return switch (type) {
            case GAS -> new GasolineEngine();
            case ELECTRIC -> new ElectronicEngine();
            case HYBRID -> new MixedHybridEngine();
        };
    }
}
