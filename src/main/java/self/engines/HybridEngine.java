package self.engines;

import self.exceptions.EngineCantStopException;
import self.exceptions.EngineIsNotRunningException;
import self.EngineState;

public class HybridEngine extends EngineBase{
    private final int ENGINES_TRANSITION_SPEED = 50;

    private final ElectricEngine electricEngine;
    private final GasEngine gasEngine;

    public HybridEngine(ElectricEngine electricEngine, GasEngine gasEngine) {
        super();
        this.electricEngine = electricEngine;
        this.gasEngine = gasEngine;
    }

    @Override
    public void startEngine() {

        this.electricEngine.startEngine();
        super.startEngine();
    }

    @Override
    public void stopEngine() throws EngineCantStopException {
        this.electricEngine.stopEngine();
        super.stopEngine();
    }

    @Override
    public void increaseSpeedTo(int newSpeed) throws EngineIsNotRunningException {
        if(this.engineState == EngineState.STOPPED) {
            throw new EngineIsNotRunningException("Can't Increase engine speed, Engine isn't running.");
        }

        while(this.internalSpeed != newSpeed && this.internalSpeed < ENGINES_TRANSITION_SPEED) {
            this.increaseSpeed();
            System.out.print("Electric ");
            this.electricEngine.increaseSpeed();
        }

        if(this.internalSpeed == ENGINES_TRANSITION_SPEED) {
            System.out.println("Changing the Engine to Gas Engine");
            this.electricEngine.decreaseSpeedTo(0);
            try {
                this.electricEngine.stopEngine();
            } catch (EngineCantStopException e) {}

            this.gasEngine.startEngine();

            try {
                this.gasEngine.increaseSpeedTo(50);
            } catch (EngineIsNotRunningException e) {}
        }

        while(this.internalSpeed != newSpeed && this.internalSpeed >= ENGINES_TRANSITION_SPEED){
            this.increaseSpeed();
            System.out.print("Gas ");
            this.gasEngine.increaseSpeed();
        }
    }

    @Override
    public void decreaseSpeedTo(int newSpeed) {
        if(this.internalSpeed == 0){
            return;
        }

        while(this.internalSpeed != newSpeed && this.internalSpeed > ENGINES_TRANSITION_SPEED){
            this.decreaseSpeed();
            System.out.print("Gas ");
            this.gasEngine.decreaseSpeed();
        }

        if(this.internalSpeed == ENGINES_TRANSITION_SPEED) {
            System.out.println("Changing the Engine to Electric Engine");


            this.gasEngine.decreaseSpeedTo(0);
            try {
                this.gasEngine.stopEngine();
            } catch (EngineCantStopException e) {}

            this.electricEngine.startEngine();

            try {
                this.electricEngine.increaseSpeedTo(ENGINES_TRANSITION_SPEED);
            } catch (EngineIsNotRunningException e) {}
        }

        while(this.internalSpeed != newSpeed && this.internalSpeed <= ENGINES_TRANSITION_SPEED) {
            this.decreaseSpeed();
            System.out.print("Electric ");
            this.electricEngine.decreaseSpeed();
        }
    }

    @Override
    public String toString() {
        return "HybridEngine{" +
                "internal State= " + this.engineState +
                ", internal speed= " + this.internalSpeed +
                ", electricEngine=" + electricEngine +
                ", gasEngine=" + gasEngine +
                '}';
    }
}
