public interface AnimalMove {
    default void move() {
        System.out.println("The " + this.getClass().getSimpleName() + " is moving.");
    }
}
