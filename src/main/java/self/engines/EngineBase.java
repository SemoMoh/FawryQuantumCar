package self.engines;

import self.exceptions.EngineCantStopException;
import self.exceptions.EngineIsNotRunningException;
import self.EngineState;

public abstract class EngineBase {
    protected int internalSpeed;
    protected EngineState engineState;

    public EngineBase() {
        this.internalSpeed = 0;
        this.engineState = EngineState.STOPPED;
    }

    public int getInternalSpeed() {
        return internalSpeed;
    }

    public EngineState getEngineState() {
        return engineState;
    }

    public void increaseSpeedTo(int newSpeed) throws EngineIsNotRunningException {
        if(this.engineState == EngineState.STOPPED) {
            throw new EngineIsNotRunningException("Can't Increase engine speed, Engine isn't running.");
        }

        while(internalSpeed != newSpeed){
            increaseSpeed();
        }
        System.out.println("Engine's speed increased to " + this.internalSpeed);
    }

    public void decreaseSpeedTo(int newSpeed){
        while(internalSpeed != newSpeed ){
            if(internalSpeed == 0){
                break;
            }
            decreaseSpeed();
        }
        System.out.println("Engine's speed decreased to " + this.internalSpeed);
    }

    public void stopEngine() throws EngineCantStopException {
        if(internalSpeed != 0){
            throw new EngineCantStopException("Engine Can't stop, internal speed is not zero.");
        }

        this.engineState = EngineState.STOPPED;
        System.out.println("Engine Stopped.");
    }

    public void startEngine() {
        if(this.engineState == EngineState.STARTED){
            System.out.println("Engine already started");
            return;
        }

        this.engineState = EngineState.STARTED;
        this.internalSpeed = 0;
        System.out.println("Engine Started");
    }

    protected void increaseSpeed(){
        internalSpeed++;
        System.out.println("Engine speed increases by 1km/h to :" + this.internalSpeed);
    }

    protected void decreaseSpeed(){
        internalSpeed--;
        System.out.println("Engine speed decreases by 1km/h to :" + this.internalSpeed);
    }

    @Override
    public String toString() {
        return "{" +
                "internalSpeed=" + internalSpeed +
                ", engineState=" + engineState +
                '}';
    }
}
