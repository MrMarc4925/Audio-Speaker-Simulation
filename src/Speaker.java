public class Speaker {
    private String location;
    private double maxDb;
    private double minDb;

    public Speaker(String location, double maxDb,double minDb) {
        this.location = location;
        this.maxDb = maxDb;
        this.minDb = minDb;
    }
    public String getLocation() {
        return location;
    }
    public double getMaxDb(){
        return maxDb;
    }
    public double getMinDb() {
        return minDb;

    }
    public boolean isClipping(double signalDb) {
        return signalDb > maxDb;
    }
    public boolean isAudible(double signalDb) {
        return signalDb >= minDb;
    }
}
