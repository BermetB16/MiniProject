package pet;

import java.util.Random;

public class Pet {
    private String name;
    private String type;
    private String breed;
    private int hunger;
    private int energy;
    private int mood;
    private int age;
    private Random random;
    private boolean isAlive;

    public Pet(String name, String type, String breed) {
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.random = new Random();
        this.isAlive = true;
        this.age = 0;
        initializeStats();
    }

    private void initializeStats() {
        switch (type.toLowerCase()) {
            case "dog":
                initializeDogStats();
                break;
            case "cat":
                initializeCatStats();
                break;
            default:
                this.hunger = 50;
                this.energy = 80;
                this.mood = 70;
        }
    }

    private void initializeDogStats() {
        switch (breed.toLowerCase()) {
            case "labrador":
                this.hunger = 60;
                this.energy = 90;
                this.mood = 80;
                break;
            case "poodle":
                this.hunger = 40;
                this.energy = 70;
                this.mood = 85;
                break;
            default:
                this.hunger = 50;
                this.energy = 80;
                this.mood = 75;
        }
    }

    private void initializeCatStats() {
        switch (breed.toLowerCase()) {
            case "siamese":
                this.hunger = 45;
                this.energy = 75;
                this.mood = 70;
                break;
            case "persian":
                this.hunger = 35;
                this.energy = 60;
                this.mood = 80;
                break;
            default:
                this.hunger = 40;
                this.energy = 70;
                this.mood = 75;
        }
    }

    // Getters
    public String getName() { return name; }
    public String getType() { return type; }
    public String getBreed() { return breed; }
    public int getHunger() { return hunger; }
    public int getEnergy() { return energy; }
    public int getMood() { return mood; }
    public int getAge() { return age; }
    public boolean isAlive() { return isAlive; }

    // Actions
    public void feed() {
        hunger = Math.max(0, hunger - 20);
        mood = Math.min(100, mood + 5);
        applyBounds();
    }

    public void play() {
        mood = Math.min(100, mood + 20);
        hunger = Math.min(100, hunger + 10);
        energy = Math.max(0, energy - 15);
        applyBounds();
    }

    public void sleep() {
        energy = Math.min(100, energy + 25);
        hunger = Math.min(100, hunger + 10);
        applyBounds();
    }

    public void doNothing() {
        hunger = Math.min(100, hunger + 5);
        mood = Math.max(0, mood - 5);
        applyBounds();
    }

    public void tick() {
        hunger = Math.min(100, hunger + 3);
        mood = Math.max(0, mood - 2);
        energy = Math.max(0, energy - 1);
        age++;

        checkVitality();
    }

    private void applyBounds() {
        hunger = Math.max(0, Math.min(100, hunger));
        energy = Math.max(0, Math.min(100, energy));
        mood = Math.max(0, Math.min(100, mood));
    }

    private void checkVitality() {
        if (hunger >= 100 || energy <= 0 || mood <= 0) {
            isAlive = false;
        }
    }

    public void randomEvent() {
        if (random.nextInt(100) < 25) {
            int event = random.nextInt(4);
            switch (event) {
                case 0:
                    mood = Math.min(100, mood + 10);
                    System.out.println("🎉 " + name + " found a toy! Mood +10");
                    break;
                case 1:
                    energy = Math.max(0, energy - 20);
                    System.out.println("😷 " + name + " got sick! Energy -20");
                    break;
                case 2:
                    playMiniGame();
                    break;
                case 3:
                    hunger = Math.min(100, hunger + 15);
                    System.out.println("🍕 " + name + " found some food! Hunger +15");
                    break;
            }
            applyBounds();
        }
    }

    private void playMiniGame() {
        System.out.println("\n--- Mini Game: Guess the Number ---");
        int numberToGuess = random.nextInt(5) + 1;
        System.out.print("Guess a number between 1-5: ");

        try {
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            int guess = scanner.nextInt();

            if (guess == numberToGuess) {
                mood = Math.min(100, mood + 15);
                System.out.println("🎊 Correct! " + name + " is happy! Mood +15");
            } else {
                System.out.println("Wrong! The number was " + numberToGuess);
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Mini game failed.");
        }
    }

    public void printStatus() {
        String face = getFace();
        System.out.println("\n" + face + " " + name + " (" + type + " - " + breed + ") " + face);
        System.out.println("Age: " + age + " turns");
        System.out.println("Hunger: " + hunger + "/100");
        System.out.println("Energy: " + energy + "/100");
        System.out.println("Mood: " + mood + "/100");
    }

    private String getFace() {
        if (mood >= 80) return "😊";
        if (mood >= 60) return "🙂";
        if (mood >= 40) return "😐";
        if (mood >= 20) return "😞";
        return "😢";
    }
}