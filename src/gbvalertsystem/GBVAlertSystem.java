/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gbvalertsystem;

import javax.swing.JOptionPane;

// Base class Person
class Person {
    private final String name;
    private final String id;
    private final int x; // X coordinate for location
    private final int y; // Y coordinate for location

    public Person(String name, String id, int x, int y) {
        this.name = name;
        this.id = id;
        this.x = x;
        this.y = y;
    }

    // Getters
    public String getName() { return name; }
    public String getId() { return id; }
    public int getX() { return x; }
    public int getY() { return y; }
}

// Victim class inherits from Person
class Victim extends Person {
    private final String phoneNumber;

    public Victim(String name, String id, int x, int y, String phoneNumber) {
        super(name, id, x, y);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}

// PoliceStation class inherits from Person
class PoliceStation extends Person {
    public PoliceStation(String name, String id, int x, int y) {
        super(name, id, x, y);
    }
}

// VoiceRecorder class for evidence collection
class VoiceRecorder {
    private boolean recording;

    public void startRecording() {
        recording = true;
    }

    public void stopRecording() {
        recording = false;
    }

    public boolean isRecording() {
        return recording;
    }
}

// Main Application
public class GBVAlertSystem {

    // Array of police stations with coordinates
    private static final PoliceStation[] policeStations = {
            new PoliceStation("Westonaria Police Station", "PS101", 2, 3),
            new PoliceStation("Randfontein Police Station", "PS102", 6, 8),
            new PoliceStation("Johannesburg Central Police Station", "PS103", 10, 12)
    };

    // Method to calculate Euclidean distance
    private static double calculateDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    // Method to find nearest police station
    private static PoliceStation findNearestStation(int vx, int vy) {
        PoliceStation nearest = policeStations[0];
        double minDistance = calculateDistance(vx, vy, nearest.getX(), nearest.getY());

        for (int i = 1; i < policeStations.length; i++) {
            double distance = calculateDistance(vx, vy, policeStations[i].getX(), policeStations[i].getY());
            if (distance < minDistance) {
                minDistance = distance;
                nearest = policeStations[i];
            }
        }
        return nearest;
    }

    // Method to simulate sending an alert
    private static void sendAlert(Victim victim) {
        PoliceStation nearest = findNearestStation(victim.getX(), victim.getY());
        VoiceRecorder recorder = new VoiceRecorder();
        recorder.startRecording();

        // Pop-up report
        JOptionPane.showMessageDialog(null,
                """
                === GBV Alert System Report ===
                
                Victim Name: """ + victim.getName() + "\n" +
                "Victim ID: " + victim.getId() + "\n" +
                "Victim Location: (" + victim.getX() + ", " + victim.getY() + ")\n" +
                "Phone Number: " + victim.getPhoneNumber() + "\n\n" +
                "Nearest Police Station Alerted:\n" +
                "Station Name: " + nearest.getName() + "\n" +
                "Station ID: " + nearest.getId() + "\n" +
                "Station Location: (" + nearest.getX() + ", " + nearest.getY() + ")\n\n" +
                "Voice Recording: " + (recorder.isRecording() ? "Started Successfully" : "Failed") + "\n" +
                "Alert Status: SENT"
        );
    }

    // Main method
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "=== Welcome to the GBV Alert System ===");

        // Step 1: Victim enters details first
        String name = JOptionPane.showInputDialog("Enter Victim Name:");
        String id = JOptionPane.showInputDialog("Enter Victim ID:");

        int x = Integer.parseInt(JOptionPane.showInputDialog("Enter Victim Location X coordinate (e.g., 5):"));
        int y = Integer.parseInt(JOptionPane.showInputDialog("Enter Victim Location Y coordinate (e.g., 7):"));

        String phone = JOptionPane.showInputDialog("Enter Victim Phone Number:");

        Victim victim = new Victim(name, id, x, y, phone);

        // Step 2: Victim must confirm to send alert
        JOptionPane.showMessageDialog(null, "Press OK to send GBV Alert...");

        // Step 3: Send alert
        sendAlert(victim);
    }
}