package pet;

import java.util.Random;

public class Game {
    private Pet pet;
    private PetMenu menu;
    private int turnsLived;

    public Game() {
        this.menu = new PetMenu();
        this.turnsLived = 0;
    }

    public void start() {
        initializePet();
        gameLoop();
    }
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }

    private void initializePet() {
        System.out.println("=== TAMAGOTCHI PET CREATOR ===");
        String name = menu.getPetName();
        String type = menu.getPetType();
        String breed = menu.getPetBreed(type);

        pet = new Pet(name, type, breed);

        System.out.println("\n🎊 Welcome " + name + " the " + breed + " " + type + "!");
        System.out.println("Take good care of your new pet!");
    }

    private void gameLoop() {
        while (pet.isAlive()) {
            turnsLived++;
            System.out.println("\n--- Turn " + turnsLived + " ---");

            pet.printStatus();
            menu.displayMainMenu();

            handleUserChoice();

            pet.randomEvent();
            pet.tick();

            // Small delay for better UX
            try { Thread.sleep(1500); } catch (InterruptedException e) {}
        }

        gameOver();
    }

    private void handleUserChoice() {
        int choice = menu.getChoice();

        switch (choice) {
            case 1:
                PetActivities.feed(pet);
                break;
            case 2:
                PetActivities.play(pet);
                break;
            case 3:
                PetActivities.sleep(pet);
                break;
            case 4:
                PetActivities.doNothing(pet);
                break;
            case 5:
                System.out.println("Thanks for playing! Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice! Please select 1-5.");
        }
    }

    private void gameOver() {
        System.out.println("\n💀 GAME OVER 💀");
        System.out.println(pet.getName() + " has passed away...");
        System.out.println("Your pet lived for " + turnsLived + " turns");
        System.out.println("Final age: " + pet.getAge() + " turns");

        menu.close();
    }
}