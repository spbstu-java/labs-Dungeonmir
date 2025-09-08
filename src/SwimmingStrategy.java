public class SwimmingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой плывет из " + from + " в " + to);
    }
}