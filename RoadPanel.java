package com.traffic.gui;

import java.awt.*;
import java.util.List;
import com.traffic.vehicles.Vehicle;

public class RoadPanel extends Canvas {
    private List<Vehicle> vehicles;
    private final int roadY = 150;
    private final int laneHeight = 60;

    public RoadPanel() {
        setPreferredSize(new Dimension(800, 400));
        setBackground(new Color(34, 139, 34)); // Green grass
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // Draw road
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, roadY, getWidth(), laneHeight * 3);

        // Draw lane markings
        g.setColor(Color.WHITE);
        int dashWidth = 30;
        int dashSpacing = 20;
        
        // Lane 1 marking
        for (int x = 0; x < getWidth(); x += dashWidth + dashSpacing) {
            g.fillRect(x, roadY + laneHeight, dashWidth, 3);
        }
        
        // Lane 2 marking
        for (int x = 0; x < getWidth(); x += dashWidth + dashSpacing) {
            g.fillRect(x, roadY + laneHeight * 2, dashWidth, 3);
        }

        // Draw traffic light post at intersection
        g.setColor(new Color(139, 69, 19)); // Brown
        g.fillRect(380, roadY - 60, 10, 60);

        // Draw vehicles
        if (vehicles != null) {
            int lane = 0;
            for (Vehicle vehicle : vehicles) {
                int x = vehicle.getPositionX();
                int y = roadY + (lane * laneHeight) + 15;
                
                Color vehicleColor;
                String type = vehicle.getType();
                
                if ("Emergency".equals(type)) {
                    vehicleColor = Color.RED;
                } else if ("Bus".equals(type)) {
                    vehicleColor = Color.ORANGE;
                } else {
                    vehicleColor = Color.BLUE;
                }

                // Draw vehicle
                g.setColor(vehicleColor);
                if ("Bus".equals(type)) {
                    g.fillRect(x, y, 50, 30);
                } else if ("Emergency".equals(type)) {
                    g.fillRect(x, y, 45, 28);
                    // Draw emergency lights
                    g.setColor(Color.WHITE);
                    g.fillOval(x + 5, y - 5, 8, 8);
                    g.setColor(Color.RED);
                    g.fillOval(x + 32, y - 5, 8, 8);
                } else {
                    g.fillRect(x, y, 40, 25);
                }

                // Draw wheels
                g.setColor(Color.BLACK);
                g.fillOval(x + 5, y + 20, 8, 8);
                g.fillOval(x + 30, y + 20, 8, 8);

                // Draw vehicle ID
                g.setColor(Color.WHITE);
                g.setFont(new Font("Arial", Font.BOLD, 10));
                g.drawString(vehicle.getVehicleId(), x + 5, y + 15);

                lane = (lane + 1) % 3;
            }
        }

        // Draw intersection marker
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("INTERSECTION", 320, roadY - 70);
    }

    @Override
    public void update(Graphics g) {
        paint(g);
    }
}
