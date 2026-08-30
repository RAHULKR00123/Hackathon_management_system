package participants;

import java.util.*;

public class ParticipantManager {

    private ArrayList<Participant> participants;
    private Scanner scanner;

    public ParticipantManager() {
        participants =new ArrayList<>();
            scanner = new Scanner(System.in);
    }

    // Register a new participant
    public void registerParticipant() {
    System.out.print("Enter Registration ID: ");
        String registrationId = scanner.nextLine();

        // It check if participant already exists
        for (Participant participant : participants) {
            if (participant.getRegistrationId().equalsIgnoreCase(registrationId)) {
                System.out.println("Participant with this Registration ID already exists.");
                return;
            }
        }

        System.out.print("Enter Participant Name: ");
        String name = scanner.nextLine();

        Participant participant = new Participant(registrationId, name);
        participants.add(participant);

        System.out.println("Participant registered successfully!");
    }

    // View all participants
    public void viewParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants registered.");
            return;
        }

        System.out.println("\n----- PARTICIPANT LIST -----");

        for (Participant participant : participants) {
            System.out.println(participant);
        }
    }

    // Search participant using Registration ID
    public void searchParticipant() {
        System.out.print("Enter Registration ID to search: ");
        String registrationId = scanner.nextLine();

        for (Participant participant : participants) {
            if (participant.getRegistrationId().equalsIgnoreCase(registrationId)) {
                System.out.println("\nParticipant Found:");
                System.out.println(participant);
                return;
            }
        }

        System.out.println("Participant not found.");
    }

    // Getter for participant list
    public ArrayList<Participant> getParticipants() {
        return participants;
    }
}