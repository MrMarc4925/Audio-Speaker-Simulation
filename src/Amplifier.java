public class Amplifier {
    private double wattage;
    public Amplifier(double wattage) {
        if (wattage > 0) {
            this.wattage = wattage;
        } else {
            System.out.println("Invalid wattage. Defaulting to 1.0 watt.");
            this.wattage = 1.0;
        }
    }
    public double getWattage() {
        return wattage;
    }
    public double getGainDecibels() {
        return 10 * Math.log10(wattage);
    }

    public double amplify(double inputDb) {
        return inputDb + getGainDecibels();
    }
}
