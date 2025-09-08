public class Hero {
    private MovementStrategy movementStrategy;
    private final String name;

    public Hero(String name, MovementStrategy movementStrategy) {
        this.name = name;
        this.movementStrategy = movementStrategy;
    }

    public void setMovementStrategy(MovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public void move(String from, String to) {
        System.out.println(name + ":");
        movementStrategy.move(from, to);
    }
}