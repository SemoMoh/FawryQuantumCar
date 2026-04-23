package self;

import self.engines.*;
import self.exceptions.CantSwapEngineException;

public class CarFactory {

    public static Car createCar(EngineType engineType){
        return new Car(CarFactory.createEngine(engineType));
    }
    public static void swapCarEngine(Car car, EngineType newEngineType) throws CantSwapEngineException {
        car.setEngine(CarFactory.createEngine(newEngineType));
    }

    private static EngineBase createEngine(EngineType engineType){
        return switch (engineType){
            case GasEngine -> new GasEngine();
            case ElectricEngine -> new ElectricEngine();
            case HybridEngine -> new HybridEngine(new ElectricEngine(), new GasEngine());
        };
    }
}
