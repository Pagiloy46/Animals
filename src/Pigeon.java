

public class Pigeon extends Bird implements AnimalBehavior {
    private String species;
    public Pigeon() {
        super();
        this.species = "Unknown";
    }
    public Pigeon(String name, String species) {
        super(name, "Grey");
        this.species = species;
    }
    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }
    @Override
    public void eat() {
        System.out.println(getName() + " the pigeon is eating grains.");
    }
    @Override
    public String getVoice() {
        return "Coo coo";
    }
    public void deliverMessage(String message) {
        System.out.println(getName() + " is delivering a message: " + message);
    }
    public String getSpecies() {
        return species;
    }
    public void setSpecies(String species) {
        this.species = species;
    }
    @Override
    public String toString() {
        return "Pigeon{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", featherColor='" + getFeatherColor() + '\'' +
                ", species='" + species + '\'' +
                '}';
    }
    @Override
    public void sleep() {
        System.out.println("Pigeon sleep");
    }
    @Override
    public void move() {
        System.out.println("Pigeon fly");
    }
}
