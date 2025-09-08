import java.util.Scanner;

interface MovementStrategy {
    void move(String from, String to);
}

class WalkingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой идет пешком из " + from + " в " + to);
    }
}

class HorseRidingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой едет на лошади из " + from + " в " + to);
    }
}

class FlyingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой летит из " + from + " в " + to);
    }
}

class CrawlingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой ползет из " + from + " в " + to);
    }
}

class SwimmingStrategy implements MovementStrategy {
    @Override
    public void move(String from, String to) {
        System.out.println("Герой плывет из " + from + " в " + to);
    }
}

class Hero {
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

public class lab01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hero hero = new Hero("Герой", new WalkingStrategy());

        while (true) {
            System.out.println("\nВыберите способ перемещения героя:");
            System.out.println("1. Пешком");
            System.out.println("2. На лошади");
            System.out.println("3. Полет");
            System.out.println("4. Ползать");
            System.out.println("5. Плыть");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (java.util.InputMismatchException exp){
                System.out.println("Неверный ввод: введите число от 0 до 5.");
                scanner.nextLine();
                continue;
            }
            scanner.nextLine();

            if (choice == 0) {
                System.out.println("Конец... The end.");
                break;
            }

            switch (choice) {
                case 1:
                    hero.setMovementStrategy(new WalkingStrategy());
                    break;
                case 2:
                    hero.setMovementStrategy(new HorseRidingStrategy());
                    break;
                case 3:
                    hero.setMovementStrategy(new FlyingStrategy());
                    break;
                case 4:
                    hero.setMovementStrategy(new CrawlingStrategy());
                    break;
                case 5:
                    hero.setMovementStrategy(new SwimmingStrategy());
                    break;
                default:
                    System.out.println("Неверный выбор, попробуйте снова.");
                    continue;
            }

            System.out.print("Введите начальную точку пути: ");
            String from = scanner.nextLine();
            System.out.print("Введите конечную точку пути: ");
            String to = scanner.nextLine();

            hero.move(from, to);
        }

        scanner.close();
    }
}