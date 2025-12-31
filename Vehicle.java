package com.traffic.vehicles;

import com.traffic.interfaces.VehicleBehavior;

public abstract class Vehicle implements VehicleBehavior, Runnable {
    protected final String vehicleId;
    protected int speed;
    protected String type;
    protected volatile boolean isMoving;
    protected volatile boolean running = true;
    protected int positionX = 0;
    protected int positionY = 0;

    // Track status printing to avoid spamming console
    protected boolean printedMoving = false;
    protected boolean printedStopped = false;

    public Vehicle(String vehicleId, int speed, String type) {
        this.vehicleId = vehicleId;
        this.speed = speed;
        this.type = type;
        this.isMoving = true;
    }

    @Override
    public void run() {
        System.out.println(vehicleId + " (" + type + ") has started its journey.");

        while (running) {
            if (isMoving) {
                move();
                printedStopped = false;
            } else {
                if (!printedStopped) {
                    stop();
                    printedStopped = true;
                }
                printedMoving = false;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(vehicleId + " stopped unexpectedly.");
                break;
            }
        }
    }

    @Override
    public void move() {
        if (!printedMoving) {
            System.out.println(vehicleId + " is moving at " + speed + " units.");
            printedMoving = true;
        }
        // Update position for GUI
        if (isMoving) {
            positionX += speed / 10;
            if (positionX > 800) positionX = 0; // Reset position
        }
    }

    @Override
    public void stop() {
        System.out.println(vehicleId + " is waiting.");
    }

    @Override
    public String getStatus() {
        return vehicleId + " - Type: " + type + ", Speed: " + speed +
                ", Status: " + (isMoving ? "Moving" : "Stopped");
    }

    public abstract void checkTraffic(boolean canProceed);

    public String getType() { return type; }
    public String getVehicleId() { return vehicleId; }
    public int getSpeed() { return speed; }
    public int getPositionX() { return positionX; }
    public int getPositionY() { return positionY; }
    public void setPositionX(int x) { this.positionX = x; }
    public void setPositionY(int y) { this.positionY = y; }
    public void setMoving(boolean moving) { this.isMoving = moving; }
    public boolean isMoving() { return isMoving; }
    public void stopThread() { this.running = false; }
}
