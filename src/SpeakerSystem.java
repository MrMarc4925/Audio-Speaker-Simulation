import java.util.Scanner;
public class SpeakerSystem {
    private PreampInput[] inputs;
    private int inputCount;

    private Speaker[] speakers;
    private int speakerCount;

    private Amplifier amplifier;

    public SpeakerSystem(Amplifier amplifier) {
        this.amplifier = amplifier;
        this.inputs = new PreampInput[10];
        this.speakers = new Speaker[10];
        this.inputCount = 0;
        this.speakerCount = 0;
    }
    public void addInput(PreampInput input) {
        if(inputCount >= inputs.length) {
            PreampInput [] temp = new PreampInput[inputs.length * 2];
            for (int i = 0; i < inputCount; i++) {
                temp[i] = inputs[i];
            }
            inputs = temp;
        }
        inputs[inputCount] = input;
        inputCount++;
    }

    public void addSpeaker(Speaker speaker) {
        if(speakerCount >= speakers.length) {
            Speaker[]temp = new Speaker [speakers.length * 2];
            for(int i = 0; i < speakerCount; i++) {
                temp[i] = speakers[i];
            }
            speakers = temp;
        }
        speakers[speakerCount] = speaker;
        speakerCount++;
    }

    public void removeInputByIndex(int index) {
        if (index < 0 || index >= inputCount) return;
        PreampInput removed = inputs[index];
        for (int i = index; i < inputCount - 1; i++) {
            inputs[i] = inputs[i + 1];
        }
        inputs[inputCount - 1] = null;
        inputCount--;
        System.out.println("Removed input at index " + index + ": " +
                removed.getInputName() + " (" + removed.getDecibels() + " dB)");
    }
    public void removeInputByName() {
        Scanner scanner = new Scanner(System.in);
        /* System.out.print("Enter the name of the input to remove: ");
        String name = scanner.nextLine();
        */
        String name = "Drums";
        for (int i = 0; i < inputCount; i++) {
            if (inputs[i].getInputName().equalsIgnoreCase(name)) {
                PreampInput removed = inputs[i];
                for (int j = i; j < inputCount - 1; j++) {
                    inputs[j] = inputs[j + 1];
                }
                inputs[inputCount - 1] = null;
                inputCount--;
                System.out.println("Removed input with name: " +
                        removed.getInputName() + " (" + removed.getDecibels() + " dB)");
                return;
            }
        }
        System.out.println("No input found with name: " + name);
    }
    public void removeHighestLevelInput() {
        if (inputCount == 0) return;
        int index = 0;
        for (int i = 1; i < inputCount; i++) {
            if (inputs[i].getDecibels() > inputs[index].getDecibels()) {
                index = i;
            }
        }
        PreampInput removed = inputs[index];
        for (int j = index; j < inputCount - 1; j++) {
            inputs[j] = inputs[j + 1];
        }
        inputs[inputCount - 1] = null;
        inputCount--;
        System.out.println("Removed highest input: " +
                removed.getInputName() + " (" + removed.getDecibels() + " dB)");
    }
    public void removeLowestLevelInput() {
        if (inputCount == 0) return;
        int index = 0;
        for (int i = 1; i < inputCount; i++) {
            if (inputs[i].getDecibels() < inputs[index].getDecibels()) {
                index = i;
            }
        }
        PreampInput removed = inputs[index];
        for (int j = index; j < inputCount - 1; j++) {
            inputs[j] = inputs[j + 1];
        }
        inputs[inputCount - 1] = null;
        inputCount--;
        System.out.println("Removed lowest input: " +
                removed.getInputName() + " (" + removed.getDecibels() + " dB)");
    }
    public void runDiagnostic() {
        System.out.println("Running diagnostics...");
        double totalInputs = 0;
        for (int i = 0; i < inputCount; i++) {
            totalInputs += inputs[i].getDecibels();
        }
        double gainDb = amplifier.getGainDecibels();
        double outputDb = amplifier.amplify(totalInputs);

        System.out.printf("Amplifier power: %.1f W --> +%.2f dB gain%n", amplifier.getWattage(), gainDb);
        System.out.printf("Combined input level: %.2f dB%n", totalInputs);
        if(outputDb > 0){
            System.out.printf("Total output level: +%.2f dB%n%n", outputDb);
        } else {
            System.out.printf("Total output level: %.2f dB%n%n", outputDb);
        }
        System.out.println("--- Speaker Output ---");
        System.out.println();

        for (int i = 0; i < speakerCount; i++) {
            Speaker s = speakers[i];
            double min = s.getMinDb();
            double max = s.getMaxDb();
            System.out.println("Speaker: " + s.getLocation());
            System.out.printf("Acceptable range: %.1f dB to %.1f dB%n", min, max);
            if (s.isClipping(outputDb)) {
                System.out.printf("Result: Signal is CLIPPING (%.2f dB > %.1f dB)%n", outputDb, max);
                System.out.println("Output: Distorted signal\n");
            } else if (!s.isAudible(outputDb)) {
                System.out.printf("Result: Signal is TOO WEAK (%.2f dB < %.1f dB)%n", outputDb, min);
                System.out.println("Output: Not audible\n");
            } else {
                System.out.println("Result: Signal is within acceptable range");
                System.out.printf("Output: Playing at %.2f dB%n%n", outputDb);
            }
        }
    }
    public void printInputs() {
        for(int i = 0; i < inputCount; i++) {
            PreampInput input = inputs[i];
            System.out.println("- " + input.getInputName() + " (" + input.getDecibels() + " dB)" );

        }
    }
    public void printSpeakers() {
        System.out.println("Speakers added: ");
        for(int i = 0; i < speakerCount; i++) {
            System.out.println("- " + speakers[i].getLocation()
            + " [Range: " + speakers[i].getMinDb()+  " Db to "  + speakers[i].getMaxDb() + " Db]" );
        }
    }
}
