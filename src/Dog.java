

public class Dog extends Mammal implements AnimalBehavior {
    private String breed;
    public Dog() {
        super();
        this.breed = "Unknown";
    }
    public Dog(String name, String breed) {
        super(name, "Brown");
        this.breed = breed;
    }
    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }
    @Override
    public void eat() {
        System.out.println(getName() + " the dog is eating dog food.");
    }
    @Override
    public String getVoice() {
        return "Woof! Woof!";
    }
    public void fetchStick() {
        System.out.println(getName() + " is fetching a stick!");
    }
    public String getBreed() {
        return breed;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }
    @Override
    public String toString() {
        return "Dog{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", furColor='" + getFurColor() + '\'' +
                ", breed='" + breed + '\'' +
                '}';
    }
    @Override
    public void sleep() {
        System.out.println("Dog sleep");
    }
    @Override
    public void move() {
        System.out.println("Dog run");
    }
}
