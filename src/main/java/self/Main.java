package self;

import self.engines.EngineType;
import self.exceptions.CantSwapEngineException;
import self.exceptions.EngineCantStopException;
import self.exceptions.EngineIsNotRunningException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Test Gas Car -------------------------");
        Car gasCar = CarFactory.createCar(EngineType.GasEngine);
        testCar(gasCar);

        System.out.println("Test Electric Car -------------------------");
        Car electricCar = CarFactory.createCar(EngineType.ElectricEngine);
        testCar(electricCar);

        System.out.println("Test Hybrid Car -------------------------");
        Car hybridCar = CarFactory.createCar(EngineType.HybridEngine);
        testCar(hybridCar);

        System.out.println("Test Change the gas's Car engine to hybrid -------------------------");
        testSwapingEngine(gasCar);
    }

    private static void testCar(Car car) {
        System.out.println("Test 1: Start then stop the car");
        tc1_startStop(car);
        System.out.println("\nTest 2: Acceleration and starting Logic");
        tc2_accelerationLogicToMax(car);
        System.out.println("\nTest 3: Breaking and stoping Logic");
        tc3_brakingLogic(car);
        System.out.println("---------------------------------");
    }

    private static void tc1_startStop(Car car){
        System.out.println("Start Car: ");
        car.start();

        System.out.println("Stop Car: ");
        try {
            car.stop();
        } catch (EngineCantStopException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void tc2_accelerationLogicToMax(Car car){
        System.out.println("Accelerating without starting (Not allowed): ");
        try {
            car.accelerate();
        } catch (EngineIsNotRunningException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Starting Car (proper way): ");
        car.start();
        System.out.println("Accelerating 11 times till getting to Max speed and beyond the max.");
        for(int i = 0; i < 11; i++){
            try {
                car.accelerate();
            } catch (EngineIsNotRunningException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Starting engine at high speed (nothing will happen): ");
        car.start();
    }

    private static void tc3_brakingLogic(Car car){
        System.out.println("Stopping the engine at high speed (Not allowed): ");
        try {
            car.stop();
        } catch (EngineCantStopException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Breaking 11 times till bellow the zero speed: ");
        for(int i = 0; i < 11; i++){
           car.brake();
        }

        System.out.println("Stopping the Car (proper way): ");
        try {
            car.stop();
        } catch (EngineCantStopException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void testSwapingEngine(Car gasCar) {
        System.out.println("Trying to swap a non stopped car (not allowed): ");
        gasCar.start();
        try {
            CarFactory.swapCarEngine(gasCar, EngineType.HybridEngine);
        } catch (CantSwapEngineException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Swaping the right way: ");
        try {
            gasCar.stop();
        } catch (EngineCantStopException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Car Before: " + gasCar);
        try {
            CarFactory.swapCarEngine(gasCar, EngineType.HybridEngine);
        } catch (CantSwapEngineException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Car After: " + gasCar);
    }
}