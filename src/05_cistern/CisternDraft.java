// NOTE: First attempt at implementing the cistern. Contains known bugs:
// 1. add() resets currentVolume to 0 before adding (line 11) — water always lost.
// 2. test() method has syntax errors (assignment = used instead of == in if-condition).
public class CisternDraft {
    private double maximumVolume;
    private double currentVolume;

    public CisternDraft(double pRadius, double pHeight) {
        // currentVolume = 0;
        maximumVolume = Math.PI * Math.pow(pRadius, 2) * pHeight;
    }

    public void add(double pVolume) {
        currentVolume = 0; // BUG: should not reset here
        if (currentVolume + pVolume <= maximumVolume) {
            currentVolume += pVolume;
        } else currentVolume = maximumVolume;

        // currentVolume = currentVolume + pVolume;
    }

    public void drain(double pVolume) {
        if (pVolume <= currentVolume) {
            currentVolume -= pVolume;
        } else currentVolume = 0;
    }

    public double getCurrentVolume() {
        return currentVolume;
    }

    public double getFillingPercentage() {
        return (currentVolume / maximumVolume) * 100;
    }

    public String toString() {
        return "Cistern Current: " + currentVolume + " Max: " + maximumVolume;
    }
}
