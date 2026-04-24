public class Car {
    private Engine engine;
    private int speed = 0;
    private boolean running = false;

    private static final int SPEED_STEP = 20;
    private static final int MAX_SPEED = 200;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        if (running) {
            System.out.println("[Car] Cannot replace engine while car is running. Stop first.");
            return;
        }
        this.engine = engine;
        System.out.println("[Car] Engine replaced: " + engine.getClass().getSimpleName());
    }

    public void start() {
        if (running) {
            System.out.println("[Car] Already running.");
            return;
        }
        speed = 0;
        running = true;
        engine.start();
        System.out.println("[Car] Car started at speed " + speed + " km/h.");
    }

    public void stop() {
        if (!running) {
            System.out.println("[Car] Car is not running.");
            return;
        }
        if (speed != 0) {
            System.out.println("[Car] Cannot stop: speed must be 0. Current speed: " + speed + " km/h.");
            return;
        }
        running = false;
        engine.stop();
        System.out.println("[Car] Car stopped.");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("[Car] Car is not running. Start first.");
            return;
        }
        if (speed >= MAX_SPEED) {
            System.out.println("[Car] Already at max speed: " + MAX_SPEED + " km/h.");
            return;
        }
        int target = Math.min(speed + SPEED_STEP, MAX_SPEED);
        while (speed < target) {
            speed++;
            engine.increase();
        }
        System.out.println("[Car] Accelerated to " + speed + " km/h.");
    }

    public void brake() {
        if (!running) {
            System.out.println("[Car] Car is not running.");
            return;
        }
        if (speed == 0) {
            System.out.println("[Car] Already at 0 km/h.");
            return;
        }
        int target = Math.max(speed - SPEED_STEP, 0);
        while (speed > target) {
            speed--;
            engine.decrease();
        }
        System.out.println("[Car] Braked to " + speed + " km/h.");
    }

    public int getSpeed() {
        return speed;
    }
}
