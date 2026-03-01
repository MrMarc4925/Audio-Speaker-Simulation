public class PreampInput {
    private String inputName;
    private double decibels;

    public PreampInput(String inputName, double decibels) {
        this.inputName = inputName;
        setDecibels(decibels);
    }
    public String getInputName() {
        return inputName;
    }
    public void setInputName(String inputname){
        this.inputName = inputName;
    }
    public double getDecibels() {
        return decibels;
    }

    public void setDecibels(double decibels) {
        if (decibels <= 0.0) {
            this.decibels = decibels;
        } else {
            System.out.println("Decibel level must be zero or negative.");
            this.decibels = decibels;
        }
    }


}
