package self;

import self.engines.EngineBase;
import self.exceptions.CantSwapEngineException;
import self.exceptions.EngineCantStopException;
import self.exceptions.EngineIsNotRunningException;

public class Car {
    private EngineBase engine;
    private int carSpeed;
    private final int MAX_SPEED = 200;
    private final int SPEED_CHANGE_AMOUNT = 20;

    public Car(EngineBase engine) {
        System.out.println("Creating a car with engine: " + engine);
        this.engine = engine;
    }

    public void setEngine(EngineBase engine) throws CantSwapEngineException {
        System.out.println("Attempting to swap " + this + " engine from: " + this.engine + " to " + engine);
        if(this.engine.getEngineState() == EngineState.STARTED){
            throw new CantSwapEngineException("Engine is Still Running, Can't swap it");
        }
        this.engine = engine;
        System.out.println("Car's after swapping: " + this);
    }

    public void accelerate() throws EngineIsNotRunningException {
        if(this.carSpeed == MAX_SPEED) {
            System.out.println("At Max Speed Already 200km/h");
            return;
        }

        this.carSpeed += SPEED_CHANGE_AMOUNT;
        System.out.println("Accelerated to: " + this.carSpeed + ". Car Advised the engine.");
        this.engine.increaseSpeedTo(this.carSpeed);
    }

    public void brake() {
        if(this.carSpeed == 0){
            System.out.println("Car Already at 0km/h.");
            return;
        }

        this.carSpeed -= SPEED_CHANGE_AMOUNT;
        System.out.println("Decelerated to: " + this.carSpeed + ". Car Advised the engine.");
        this.engine.decreaseSpeedTo(this.carSpeed);
    }

    public void stop() throws EngineCantStopException {
        this.engine.stopEngine();
        System.out.println("Car is Stopped");
    }

    public void start() {
        if(this.engine.getEngineState() == EngineState.STARTED){
            return;
        }

        this.engine.startEngine();
        System.out.println("Car is Started");
    }

    @Override
    public String toString() {
        return "Car{" +
                "engine=" + engine +
                ", carSpeed=" + carSpeed +
                ", MAX_SPEED=" + MAX_SPEED +
                ", SPEED_CHANGE_AMOUNT=" + SPEED_CHANGE_AMOUNT +
                '}';
    }
}
