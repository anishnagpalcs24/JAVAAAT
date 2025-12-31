package com.traffic.intersections;

import com.traffic.vehicles.*;
import com.traffic.emergency.EmergencyVehicle;
import com.traffic.interfaces.TrafficControl.LightState;
import java.util.ArrayList;
import java.util.List;

public class SimulationManager {

    public static void main(String[] args) {
        System.out.println("--- Starting Traffic Simulation System ---");

        // 1. Create Traffic Light Controller (Thread)
        TrafficLightController mainController = new TrafficLightController("Main");
        Thread controllerThread = new Thread(mainController);
        controllerThread.start(); // Start the light cycling

        // 2. Create Vehicles (Threads)
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Car("C101", 30));
        vehicles.add(new Bus("B201", 20)); // Assume Bus/Truck classes exist and extend Vehicle
        vehicles.add(new Car("C102", 40));
       
        // Create an Emergency Vehicle (special thread)
        EmergencyVehicle ambulance = new EmergencyVehicle("E911", 60, mainController);

        // 3. Start Vehicle Threads
        for (Vehicle v : vehicles) {
            new Thread(v).start();
        }
       
        // 4. Main Simulation Loop for Traffic Logic
        try {
            for (int i = 0; i < 15; i++) { // Run simulation for 15 seconds
                Thread.sleep(1000); // 1-second tick
                LightState currentLight = mainController.getCurrentLight();

                // Check traffic for all vehicles
                for (Vehicle v : vehicles) {
                    boolean proceed = mainController.canProceed(v.getType(), currentLight);
                    v.checkTraffic(proceed);
                }
               
                // Dispatch emergency vehicle after a delay
                if (i == 10) {
                     new Thread(ambulance).start();
                }
            }
           
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            // Stop the controller and all vehicles (in a real system)
            // For this basic simulation, we'll let it naturally exit
            System.out.println("\n--- Traffic Simulation Ended ---");
        }
    }
}
