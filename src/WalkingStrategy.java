public class WalkingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой идет пешком из " + from + " в " + to);
    }
}