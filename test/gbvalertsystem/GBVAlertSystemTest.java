/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package gbvalertsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GBVAlertSystemTest {

    @Test
    public void testVictimCreation() {
        Victim v = new Victim("Lerato", "9308210456083", 5, 6, "0821234567");
        assertEquals("Lerato", v.getName());
        assertEquals("9308210456083", v.getId());
        assertEquals(5, v.getX());
        assertEquals(6, v.getY());
        assertEquals("0821234567", v.getPhoneNumber());
    }

    @Test
    public void testPoliceStationCreation() {
        PoliceStation ps = new PoliceStation("Randfontein Police Station", "PS102", 6, 8);
        assertEquals("Randfontein Police Station", ps.getName());
        assertEquals("PS102", ps.getId());
    }

    @Test
    public void testVoiceRecorder() {
        VoiceRecorder recorder = new VoiceRecorder();
        recorder.startRecording();
        assertTrue(recorder.isRecording());
        recorder.stopRecording();
        assertFalse(recorder.isRecording());
    }

    @Test
    public void testNearestStation() {
        Victim v = new Victim("Test", "12345", 5, 6, "0821111111");
        PoliceStation nearest = GBVAlertSystemTestHelper.findNearestStationForTest(v.getX(), v.getY());
        assertEquals("Randfontein Police Station", nearest.getName());
    }
}

// Helper for testing (simulate calling private method)
class GBVAlertSystemTestHelper {
    private static final PoliceStation[] policeStations = {
            new PoliceStation("Westonaria Police Station", "PS101", 2, 3),
            new PoliceStation("Randfontein Police Station", "PS102", 6, 8),
            new PoliceStation("Johannesburg Central Police Station", "PS103", 10, 12)
    };

    private static double calculateDistance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    public static PoliceStation findNearestStationForTest(int vx, int vy) {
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
}
