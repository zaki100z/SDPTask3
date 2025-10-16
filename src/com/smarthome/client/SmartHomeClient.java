package com.smarthome.client;

import com.smarthome.subsystems.*;
import com.smarthome.facade.SmartHomeFacade;

/**
 * Client code demonstrating the simplified interface provided by Facade
 * Shows how complex subsystem coordination is hidden from the client
 * Follows Clean Code principles with clear, readable main method
 */
public class SmartHomeClient {
    public static void main(String[] args) {
        System.out.println(" SMART HOME FACADE PATTERN DEMONSTRATION");
        System.out.println("===========================================\n");

        // Initialize subsystem components
        System.out.println("Initializing subsystem components...");
        LightingSystem lighting = new LightingSystem();
        ClimateControlSystem climate = new ClimateControlSystem();
        SecuritySystem security = new SecuritySystem();
        EntertainmentSystem entertainment = new EntertainmentSystem();

        // Create facade - single entry point to all subsystems
        System.out.println("Creating SmartHomeFacade...");
        SmartHomeFacade smartHome = new SmartHomeFacade(lighting, climate, security, entertainment);

        // Demonstrate simplified interface - client doesn't need to know subsystem details
        System.out.println("DAILY HOME ROUTINE SIMULATION");
        System.out.println("================================\n");

        // Scenario 1: Morning to leaving home
        System.out.println("8:00 AM - Starting day...");
        smartHome.goodMorningMode();

        // Scenario 2: Leaving for work
        System.out.println("9:00 AM - Leaving for work...");
        smartHome.leaveHome();

        // Scenario 3: Returning home
        System.out.println("6:00 PM - Returning from work...");
        smartHome.returnHome();

        // Scenario 4: Evening entertainment
        System.out.println(" 8:00 PM - Movie time...");
        smartHome.startMovieNight();

        // Scenario 5: Night routine
        System.out.println(" 11:00 PM - Bedtime...");
        smartHome.goodNightMode();

        // Demonstrate direct subsystem access (escape hatch)
        System.out.println("️ DEMONSTRATING DIRECT SUBSYSTEM ACCESS");
        System.out.println("========================================");
        System.out.println("Custom lighting adjustment (bypassing facade):");
        smartHome.customLighting(75);

        System.out.println("ALL SMART HOME OPERATIONS COMPLETED SUCCESSFULLY!");

        // Display final states
        displaySystemStatus(lighting, climate, security, entertainment);
    }
    /**
     * Helper method to display current system status
     * Demonstrates that subsystems maintain their own state
     */
    private static void displaySystemStatus(LightingSystem lighting,
                                            ClimateControlSystem climate,
                                            SecuritySystem security,
                                            EntertainmentSystem entertainment) {
        System.out.println("FINAL SYSTEM STATUS:");
        System.out.println("========================");
        System.out.println("Lighting - Main Lights: " + (lighting.isMainLightsOn() ? "ON" : "OFF") +
                ", Brightness: " + lighting.getBrightnessLevel() + "%");
        System.out.println("Climate - Temperature: " + climate.getCurrentTemperature() + "°C" +
                ", AC: " + (climate.isAcRunning() ? "ON" : "OFF") +
                ", Heater: " + (climate.isHeaterRunning() ? "ON" : "OFF"));
        System.out.println(" Security - Alarm: " + (security.isAlarmArmed() ? "ARMED" : "DISARMED") +
                ", Cameras: " + (security.isCamerasRecording() ? "RECORDING" : "OFF") +
                ", Doors: " + (security.isDoorsLocked() ? "LOCKED" : "UNLOCKED"));
        System.out.println(" Entertainment - TV: " + (entertainment.isTvOn() ? "ON" : "OFF") +
                ", Sound: " + (entertainment.isSoundSystemOn() ? "ON" : "OFF") +
                ", Volume: " + entertainment.getVolumeLevel());
    }
}