public class FlyingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой летит из " + from + " в " + to);
    }
}