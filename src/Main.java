

public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[6];
        animals[0] = new Mammal();
        animals[0].setName("Generic Mammal");
        animals[1] = new Bird("Tweety", "Yellow");
        animals[2] = new Fish("Nemo", 1, 0.2, "Saltwater");
        animals[3] = new Dog("Rex", 5, 20.5, "Brown", "Labrador");
        animals[4] = new Pigeon("Sky", "Rock pigeon");
        animals[5] = new Blowfish("Puffy", true);
        for (int i = 0; i < animals.length; i++) {
            System.out.println("---- Animal at index " + i + " ----");
            System.out.println(animals[i].toString());
            animals[i].eat();
            System.out.println("Voice: " + animals[i].getVoice());
            System.out.println();
        }
        Dog dog = (Dog) animals[3];
        dog.fetchStick();
        Pigeon pigeon = (Pigeon) animals[4];
        pigeon.deliverMessage("Hello from Java inheritance!");
        Blowfish blowfish = (Blowfish) animals[5];
        blowfish.puffUp();
        System.out.println("=== Moving animals (AnimalMove) ===");
        for (Animal a : animals) {
            a.move();
        }
        System.out.println("=== Animal names (AnimalName) ===");
        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }
        System.out.println("=== AnimalBehavior (sleep) ===");
        AnimalBehavior[] behaviors = new AnimalBehavior[3];
        behaviors[0] = new Dog("Burek", "Husky");
        behaviors[1] = new Pigeon("Postman", "City pigeon");
        behaviors[2] = new Blowfish("Spike", true);
        for (int i = 0; i < behaviors.length; i++) {
            System.out.println("Index " + i + ":");
            behaviors[i].sleep();
        }
    }
}
