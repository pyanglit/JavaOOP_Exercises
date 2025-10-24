package Pet;

public class PetMain {
    public static void main(String[] args) {
        Dog myDog = new Dog("Budd", 4, "Rubber");
        Bird myBird = new Bird("Chirpy", 2, 25.5);

        myDog.displayPetDetails();
        System.out.println();
        myBird.displayPetDetails();
    }
}