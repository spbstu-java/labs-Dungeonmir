public class CrawlingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой ползет из " + from + " в " + to);
    }
}