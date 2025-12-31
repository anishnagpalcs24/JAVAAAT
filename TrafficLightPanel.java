package com.traffic.gui;

import java.awt.*;
import com.traffic.interfaces.TrafficControl.LightState;

public class TrafficLightPanel extends Panel {
    private LightState currentState = LightState.RED;
    private final int lightSize = 40;

    public TrafficLightPanel() {
        setPreferredSize(new Dimension(60, 140));
        setBackground(Color.DARK_GRAY);
    }

    public void setLightState(LightState state) {
        this.currentState = state;
        repaint();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        
        int x = 10;
        int y = 10;
        int spacing = 45;

        // Draw traffic light background
        g.setColor(Color.BLACK);
        g.fillRoundRect(5, 5, 50, 130, 10, 10);

        // Red light
        if (currentState == LightState.RED) {
            g.setColor(Color.RED);
        } else {
            g.setColor(new Color(80, 0, 0));
        }
        g.fillOval(x, y, lightSize, lightSize);
        g.setColor(Color.BLACK);
        g.drawOval(x, y, lightSize, lightSize);

        // Yellow light
        y += spacing;
        if (currentState == LightState.YELLOW) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(new Color(80, 80, 0));
        }
        g.fillOval(x, y, lightSize, lightSize);
        g.setColor(Color.BLACK);
        g.drawOval(x, y, lightSize, lightSize);

        // Green light
        y += spacing;
        if (currentState == LightState.GREEN || currentState == LightState.EMERGENCY_PRIORITY) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(new Color(0, 80, 0));
        }
        g.fillOval(x, y, lightSize, lightSize);
        g.setColor(Color.BLACK);
        g.drawOval(x, y, lightSize, lightSize);

        // Show emergency text if EMERGENCY_PRIORITY
        if (currentState == LightState.EMERGENCY_PRIORITY) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 10));
            g.drawString("EMERGENCY", 5, 10);
        }
    }
}
