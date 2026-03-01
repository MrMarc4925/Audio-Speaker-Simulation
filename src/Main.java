// Marc Bordelon
// C00114443
// CMPS 260, Section 003 Number ------
// Programming Assignment : 4 Number ------
// Due Date : 4/14/2025 Date : 4/14/2025
// Program Description: This project models a basic audio system using OOP.
// It includes preamp inputs with negative dB levels, an amplifier that boosts the
// signal based on wattage, and speakers that check for signal clipping or inaudibility.
// The system supports adding/removing components and running diagnostics to evaluate audio
// performance.
// ===================================
// *** Certificate of Authenticity ***
// ===================================
// I certify that all Java code in this project is entirely my own work,
// and I have not shared it with any person or website before the
// deadline or within the 24-hour extension period.
// ------ Optionally, describe any assistance received ------
// I received assistance from [insert name] in a manner that complies
// with the plagiarism policies outlined in the syllabus and does not
// constitute academic dishonesty. [describe the type of assistance]
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.print("Enter the amplifier wattage (e.g 5 - 500): ");
        double watts = scanner.nextDouble();//475 Watts works best with the amount of instruments
        System.out.println();

        Amplifier amp = new Amplifier(watts);
        System.out.println("Amplifier created with " + amp.getWattage() + " watts.");
        System.out.println();

        SpeakerSystem system = new SpeakerSystem(amp);
        System.out.println("Speaker system initiated.");
        System.out.println();

        system.addInput(new PreampInput("Vocal Mic", -6.5));
        system.addInput(new PreampInput("Vocal Mic", -4.3));
        system.addInput(new PreampInput("Guitar", -10.7));
        system.addInput(new PreampInput("Guitar", -8.1));
        system.addInput(new PreampInput("Piano", -3.5));
        system.addInput(new PreampInput("Drums", -2.6));
        system.addInput(new PreampInput("Bass Guitar", -13.0));
        system.addInput(new PreampInput("Flaming Electric Triangle", -6.8));

        System.out.println("Initial inputs added: ");
        system.printInputs();
        System.out.println();

        system.addSpeaker(new Speaker("Stage Left Main Speaker", 35.0, 4.0));
        system.addSpeaker(new Speaker("Stage Right Main Speaker", 40.0, 4.0));
        system.addSpeaker(new Speaker("Center Stage Main Speaker", 7.0,1.0));
        system.printSpeakers();
        System.out.println();

        system.removeInputByIndex(2);
        system.removeInputByName();
        system.removeHighestLevelInput();
        system.removeLowestLevelInput();
        System.out.println();

        System.out.println("Remaining Inputs:");
        system.printInputs();
        System.out.println();

        system.runDiagnostic();

        system.removeLowestLevelInput();
        System.out.println();

        PreampInput newInput = new PreampInput("Condenser Mic", -2.0);
        system.addInput(newInput);
        System.out.println("Added input: " + newInput.getInputName() + " (" + newInput.getDecibels() + " dB)");
        System.out.println();

        System.out.println("Active inputs: ");
        system.printInputs();
        System.out.println();

        system.runDiagnostic();

    }
}