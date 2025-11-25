

public class Bird extends Animal {
    private String featherColor;
    public Bird() {
        super();
        this.featherColor = "Unknown";
    }
    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }
    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }
    @Override
    public void eat() {
        System.out.println(getName() + " (bird) is pecking seeds.");
    }
    @Override
    public String getVoice() {
        return "Chirp chirp";
    }
    public String getFeatherColor() {
        return featherColor;
    }
    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
    }
    @Override
    public String toString() {
        return "Bird{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", weight=" + getWeight() +
                ", featherColor='" + featherColor + '\'' +
                '}';
    }
}

