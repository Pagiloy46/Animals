

public class Fish extends Animal {
    private String waterType;
    public Fish() {
        super();
        this.waterType = "Unknown";
    }
    public Fish(String name, String waterType) {
        super(name);
        this.waterType = waterType;
    }
    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }
    @Override
    public void eat() {
        System.out.println(getName() + " (fish) is eating small particles in water.");
    }
    @Override
    public String getVoice() {
        return "Fish usually don't make audible sounds";
    }
    public String getWaterType() {
        return waterType;
    }
    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }
    @Override
    public String toString() {
        return "Fish{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", waterType='" + waterType + '\'' +
                '}';
    }
}
