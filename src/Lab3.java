import java.util.Scanner;

public class Lab3 {
    static void main(String[] args) {
            Translator translator = new Translator();
        try (Scanner scanner = new Scanner(System.in)) {
            String msg = "Введите текст для перевода (или 'q!' чтобы закрыть):";
            String filePath;
            if (args.length > 0) {
                filePath = args[0];
            } else {
                System.out.println("Введите путь (для пути по умолчанию нажмите Enter):");
                filePath = scanner.nextLine().trim();
                if (filePath.isEmpty()) {
                    filePath = "./out/production/labs/dictionary.txt";
                }
            }

            // Load dictionary from file
            translator.loadDictionary(filePath);


            System.out.println(msg);
            while (true) {
                String input = scanner.nextLine();
                if ("q!".equalsIgnoreCase(input)) {
                    break;
                }
                String translated = translator.translate(input);
                System.out.println("Перевод: " + translated);
                System.out.println(msg);
            }
        } catch (Translator.FileReadException | Translator.InvalidFileFormatException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
        }
}