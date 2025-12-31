package com.traffic.intersections;

import com.traffic.interfaces.TrafficControl;
import java.util.concurrent.TimeUnit;

public class TrafficLightController implements TrafficControl, Runnable {
    private final String intersectionId;
    private volatile LightState currentLight;
    private volatile boolean running = true;

    public TrafficLightController(String intersectionId) {
        this.intersectionId = intersectionId;
        this.currentLight = LightState.RED;
    }

    @Override
    public void setLightState(String intersectionId, LightState state) {
        if (this.intersectionId.equals(intersectionId)) {
            this.currentLight = state;
            System.out.println("\n*** Intersection " + intersectionId + " light changed to: " + state + " ***\n");
        }
    }

    @Override
    public boolean canProceed(String vehicleType, LightState currentLight) {
        if (currentLight == LightState.EMERGENCY_PRIORITY) {
            return vehicleType.equals("Emergency");
        }
        return currentLight == LightState.GREEN;
    }

    @Override
    public void run() {
        while (running) {
            try {
                setLightState(intersectionId, LightState.RED);
                TimeUnit.SECONDS.sleep(5);

                if (!running) break;

                setLightState(intersectionId, LightState.GREEN);
                TimeUnit.SECONDS.sleep(10);

                if (!running) break;

                setLightState(intersectionId, LightState.YELLOW);
                TimeUnit.SECONDS.sleep(3);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Traffic light cycle interrupted.");
                break;
            }
        }
    }

    public LightState getCurrentLight() { return currentLight; }
    public void stopController() { this.running = false; }
}
