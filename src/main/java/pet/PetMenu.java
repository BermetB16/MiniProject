package pet;

import java.util.Scanner;


public class PetMenu {
    private Scanner scanner;

    public PetMenu() {
        this.scanner = new Scanner(System.in);
    }

    public void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1 - Feed");
        System.out.println("2 - Play");
        System.out.println("3 - Sleep");
        System.out.println("4 - Do Nothing");
        System.out.println("5 - Exit");
        System.out.print("Choose action: ");
    }

    public int getChoice() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // clear buffer
            return -1;
        }
    }

    public String getPetName() {
        System.out.print("Enter pet's name: ");
        return scanner.next();
    }

    public String getPetType() {
        System.out.println("\n=== CHOOSE PET TYPE ===");
        System.out.println("1 - Dog");
        System.out.println("2 - Cat");
        System.out.print("Choose type (1-2): ");

        int choice = getChoice();
        switch (choice) {
            case 1: return "Dog";
            case 2: return "Cat";
            default:
                System.out.println("Invalid choice! Defaulting to Dog.");
                return "Dog";
        }
    }

    public String getPetBreed(String type) {
        System.out.println("\n=== CHOOSE " + type.toUpperCase() + " BREED ===");

        if (type.equalsIgnoreCase("Dog")) {
            System.out.println("1 - Labrador");
            System.out.println("2 - Poodle");
            System.out.print("Choose breed (1-2): ");
        } else if (type.equalsIgnoreCase("Cat")) {
            System.out.println("1 - Siamese");
            System.out.println("2 - Persian");
            System.out.print("Choose breed (1-2): ");
        } else {
            System.out.print("Enter breed: ");
            return scanner.next();
        }

        int choice = getChoice();
        return getBreedByName(type, choice);
    }

    private String getBreedByName(String type, int choice) {
        if (type.equalsIgnoreCase("Dog")) {
            switch (choice) {
                case 1: return "Labrador";
                case 2: return "Poodle";
                default:
                    System.out.println("Invalid choice! Defaulting to Labrador.");
                    return "Labrador";
            }
        } else if (type.equalsIgnoreCase("Cat")) {
            switch (choice) {
                case 1: return "Siamese";
                case 2: return "Persian";
                default:
                    System.out.println("Invalid choice! Defaulting to Siamese.");
                    return "Siamese";
            }
        }
        return "Unknown";
    }

    public void close() {
        scanner.close();
    }
}