package pet;

public class PetActivities {
    public static void feed(Pet pet) {
        pet.feed();
        System.out.println("🍖 You fed " + pet.getName() + ". Hunger decreased!");
    }

    public static void play(Pet pet) {
        pet.play();
        System.out.println("🎾 You played with " + pet.getName() + ". Mood improved!");
    }

    public static void sleep(Pet pet) {
        pet.sleep();
        System.out.println("💤 " + pet.getName() + " slept. Energy restored!");
    }

    public static void doNothing(Pet pet) {
        pet.doNothing();
        System.out.println("⏳ You did nothing with " + pet.getName());
    }
}