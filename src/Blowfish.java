

public class Blowfish extends Fish implements AnimalBehavior {
    private boolean poisonous;
    public Blowfish() {
        super();
        this.poisonous = true;
    }
    public Blowfish(String name, boolean poisonous) {
        super(name, "Saltwater");
        this.poisonous = poisonous;
    }
    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }
    @Override
    public void eat() {
        System.out.println(getName() + " the blowfish is eating small crustaceans.");
    }
    @Override
    public String getVoice() {
        return "Blowfish is silent but dangerous.";
    }
    public void puffUp() {
        System.out.println(getName() + " is puffing up to scare predators!");
    }
    public boolean isPoisonous() {
        return poisonous;
    }
    public void setPoisonous(boolean poisonous) {
        this.poisonous = poisonous;
    }
    @Override
    public String toString() {
        return "Blowfish{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", waterType='" + getWaterType() + '\'' +
                ", poisonous=" + poisonous +
                '}';
    }
    @Override
    public void sleep() {
        System.out.println("Blowfish sleep");
    }
    @Override
    public void move() {
        System.out.println("Blowfish swim");
    }
}