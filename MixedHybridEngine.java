public class MixedHybridEngine implements Engine {
    private final GasolineEngine gasEngine = new GasolineEngine();
    private final ElectronicEngine electricEngine = new ElectronicEngine();
    private Engine activeEngine = null;
    private int speed = 0;
    private boolean running = false;

    @Override
    public void start() {
        running = true;
        speed = 0;
        // Start at speed 0 -> electric takes over
        electricEngine.start();
        activeEngine = electricEngine;
        System.out.println("[MixedHybridEngine] Started. Using ElectronicEngine (speed < 50).");
    }

    @Override
    public void stop() {
        running = false;
        speed = 0;
        activeEngine.stop();
        activeEngine = null;
        System.out.println("[MixedHybridEngine] Stopped.");
    }

    @Override
    public void increase() {
        if (!running) return;
        speed++;
        switchEngineIfNeeded();
        activeEngine.increase();
    }

    @Override
    public void decrease() {
        if (!running || speed == 0) return;
        speed--;
        switchEngineIfNeeded();
        activeEngine.decrease();
    }

    private void switchEngineIfNeeded() {
        if (speed < 50 && activeEngine != electricEngine) {
            System.out.println("[MixedHybridEngine] Switching to ElectronicEngine (speed < 50).");
            gasEngine.stop();
            electricEngine.start();
            syncEngineSpeed(electricEngine, speed);
            activeEngine = electricEngine;
        } else if (speed >= 50 && activeEngine != gasEngine) {
            System.out.println("[MixedHybridEngine] Switching to GasolineEngine (speed >= 50).");
            electricEngine.stop();
            gasEngine.start();
            syncEngineSpeed(gasEngine, speed);
            activeEngine = gasEngine;
        }
    }

    private void syncEngineSpeed(Engine engine, int targetSpeed) {
        // Bring internal engine speed up to the current car speed
        for (int i = 0; i < targetSpeed; i++) {
            engine.increase();
        }
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
