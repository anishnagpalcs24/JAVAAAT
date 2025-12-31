package com.traffic.gui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import com.traffic.vehicles.*;
import com.traffic.emergency.EmergencyVehicle;
import com.traffic.intersections.TrafficLightController;
import com.traffic.interfaces.TrafficControl.LightState;

public class TrafficSimulationGUI extends Frame implements Runnable {
    private TrafficLightController controller;
    private Thread controllerThread;
    private List<Vehicle> vehicles;
    private List<Thread> vehicleThreads;
    private RoadPanel roadPanel;
    private TrafficLightPanel trafficLightPanel;
    private TextArea statusArea;
    private Button startButton, stopButton, addCarButton, addBusButton, emergencyButton;
    private boolean simulationRunning = false;
    private int carCounter = 1;
    private int busCounter = 1;
    private int emergencyCounter = 1;
    private Thread animationThread;

    public TrafficSimulationGUI() {
        super("Traffic Simulation System - Java AWT");
        
        // Initialize collections
        vehicles = new ArrayList<>();
        vehicleThreads = new ArrayList<>();
        
        // Setup GUI
        setupGUI();
        
        // Window listener for closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                stopSimulation();
                System.exit(0);
            }
        });
        
        setSize(1000, 700);
        setVisible(true);
    }

    private void setupGUI() {
        setLayout(new BorderLayout(10, 10));
        
        // Top panel - Title
        Panel titlePanel = new Panel();
        titlePanel.setBackground(new Color(70, 130, 180));
        Label titleLabel = new Label("TRAFFIC SIMULATION SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
        
        // Center panel - Road and Traffic Light
        Panel centerPanel = new Panel(new BorderLayout());
        
        // Road panel
        roadPanel = new RoadPanel();
        centerPanel.add(roadPanel, BorderLayout.CENTER);
        
        // Traffic light on the right
        Panel lightContainer = new Panel(new FlowLayout(FlowLayout.CENTER));
        lightContainer.setBackground(Color.LIGHT_GRAY);
        trafficLightPanel = new TrafficLightPanel();
        Label lightLabel = new Label("Main Intersection");
        lightLabel.setFont(new Font("Arial", Font.BOLD, 12));
        Panel lightPanel = new Panel(new BorderLayout());
        lightPanel.add(lightLabel, BorderLayout.NORTH);
        lightPanel.add(trafficLightPanel, BorderLayout.CENTER);
        lightContainer.add(lightPanel);
        centerPanel.add(lightContainer, BorderLayout.EAST);
        
        add(centerPanel, BorderLayout.CENTER);
        
        // Bottom panel - Controls and Status
        Panel bottomPanel = new Panel(new BorderLayout());
        
        // Control buttons
        Panel controlPanel = new Panel(new FlowLayout());
        controlPanel.setBackground(Color.LIGHT_GRAY);
        
        startButton = new Button("Start Simulation");
        startButton.setBackground(new Color(144, 238, 144));
        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                startSimulation();
            }
        });
        
        stopButton = new Button("Stop Simulation");
        stopButton.setBackground(new Color(255, 160, 122));
        stopButton.setEnabled(false);
        stopButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stopSimulation();
            }
        });
        
        addCarButton = new Button("Add Car");
        addCarButton.setEnabled(false);
        addCarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCar();
            }
        });
        
        addBusButton = new Button("Add Bus");
        addBusButton.setEnabled(false);
        addBusButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addBus();
            }
        });
        
        emergencyButton = new Button("Emergency Vehicle!");
        emergencyButton.setBackground(Color.RED);
        emergencyButton.setForeground(Color.WHITE);
        emergencyButton.setEnabled(false);
        emergencyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispatchEmergency();
            }
        });
        
        controlPanel.add(startButton);
        controlPanel.add(stopButton);
        controlPanel.add(addCarButton);
        controlPanel.add(addBusButton);
        controlPanel.add(emergencyButton);
        
        bottomPanel.add(controlPanel, BorderLayout.NORTH);
        
        // Status area
        statusArea = new TextArea("Welcome to Traffic Simulation System\nClick 'Start Simulation' to begin.\n", 8, 80);
        statusArea.setEditable(false);
        statusArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        bottomPanel.add(statusArea, BorderLayout.CENTER);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void startSimulation() {
        if (!simulationRunning) {
            simulationRunning = true;
            
            // Create and start traffic controller
            controller = new TrafficLightController("Main");
            controllerThread = new Thread(controller);
            controllerThread.start();
            
            // Add initial vehicles
            addCar();
            addCar();
            addBus();
            
            // Start animation thread
            animationThread = new Thread(this);
            animationThread.start();
            
            // Update buttons
            startButton.setEnabled(false);
            stopButton.setEnabled(true);
            addCarButton.setEnabled(true);
            addBusButton.setEnabled(true);
            emergencyButton.setEnabled(true);
            
            appendStatus("Simulation started!");
        }
    }

    private void stopSimulation() {
        if (simulationRunning) {
            simulationRunning = false;
            
            // Stop controller
            if (controller != null) {
                controller.stopController();
            }
            
            // Stop all vehicles
            for (Vehicle v : vehicles) {
                v.stopThread();
            }
            
            // Update buttons
            startButton.setEnabled(true);
            stopButton.setEnabled(false);
            addCarButton.setEnabled(false);
            addBusButton.setEnabled(false);
            emergencyButton.setEnabled(false);
            
            appendStatus("Simulation stopped!");
        }
    }

    private void addCar() {
        Car car = new Car("C" + carCounter++, 30 + (int)(Math.random() * 20));
        car.setPositionX((int)(Math.random() * 100));
        vehicles.add(car);
        Thread t = new Thread(car);
        vehicleThreads.add(t);
        t.start();
        roadPanel.setVehicles(vehicles);
        appendStatus("Added: " + car.getVehicleId());
    }

    private void addBus() {
        Bus bus = new Bus("B" + busCounter++, 20 + (int)(Math.random() * 15));
        bus.setPositionX((int)(Math.random() * 100));
        vehicles.add(bus);
        Thread t = new Thread(bus);
        vehicleThreads.add(t);
        t.start();
        roadPanel.setVehicles(vehicles);
        appendStatus("Added: " + bus.getVehicleId());
    }

    private void dispatchEmergency() {
        EmergencyVehicle emergency = new EmergencyVehicle("E" + emergencyCounter++, 60, controller);
        emergency.setPositionX(0);
        vehicles.add(emergency);
        Thread t = new Thread(emergency);
        vehicleThreads.add(t);
        t.start();
        appendStatus("!!! EMERGENCY VEHICLE DISPATCHED !!!");
    }

    private void appendStatus(String message) {
        statusArea.append(message + "\n");
        // Auto scroll to bottom
        statusArea.setCaretPosition(statusArea.getText().length());
    }

    @Override
    public void run() {
        // Animation loop
        while (simulationRunning) {
            try {
                // Update traffic light display
                if (controller != null) {
                    LightState currentLight = controller.getCurrentLight();
                    trafficLightPanel.setLightState(currentLight);
                    
                    // Update vehicle traffic checking
                    for (Vehicle v : vehicles) {
                        boolean canProceed = controller.canProceed(v.getType(), currentLight);
                        v.checkTraffic(canProceed);
                    }
                }
                
                // Repaint road
                roadPanel.repaint();
                
                Thread.sleep(100); // 10 FPS
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public static void main(String[] args) {
        new TrafficSimulationGUI();
    }
}
