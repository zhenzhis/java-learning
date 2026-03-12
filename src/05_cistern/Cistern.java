class Cistern {
    double maximumVolume;
    double currentVolume;

    Cistern(double pRadius, double pHeight) {
        maximumVolume = Math.PI * pRadius * pRadius * pHeight;
        currentVolume = 0;
    }

    public void add(double pVolume) {
        currentVolume += pVolume;
        if (currentVolume > maximumVolume)
            currentVolume = maximumVolume;
    }

    public void drain(double pVolume) {
        currentVolume -= pVolume;
        if (currentVolume < 0)
            currentVolume = 0;
    }

    public double getCurrentVolume() {
        return currentVolume;
    }

    public double getFillRate() {
        return (currentVolume / maximumVolume) * 100;
    }

    public String toString() {
        return "Cistern: " + currentVolume + "L / " + maximumVolume + "L (" + getFillRate() + "%)";
    }
}
