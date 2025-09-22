import java.util.*;

public class lab4 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<String> strings = Arrays.asList("hello", "world", "java");
        int[] array = {1, 3, 4, 6, 7, 8};
        List<String> emptyStrings = Collections.emptyList();
        List<Integer> emptyNumbers = Collections.emptyList();

        System.out.println("Среднее значение списка " + numbers + ": " + StreamApiMethods.average(numbers));
        System.out.println("Среднее значение пустого списка: " + StreamApiMethods.average(emptyNumbers));

        System.out.println("\nВерхний регистр с префиксом для " + strings + ": " +  StreamApiMethods.toUpperCaseWithPrefix(strings));
        System.out.println("Верхний регистр с префиксом для пустого списка: " +  StreamApiMethods.toUpperCaseWithPrefix(emptyStrings));

        System.out.println("\nКвадраты уникальных элементов в " + numbers + ": " +  StreamApiMethods.squaresOfUniqueElements(numbers));
        System.out.println("Квадраты уникальных элементов в пустом списке: " +  StreamApiMethods.squaresOfUniqueElements(emptyNumbers));

        try {
            System.out.println("\nПоследний элемент коллекции " + strings + ": " +  StreamApiMethods.lastElement(strings));
            System.out.println("Последний элемент пустой коллекции: " +  StreamApiMethods.lastElement(emptyStrings));
        } catch (EmptyCollectionException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\nСумма чётных чисел в " + Arrays.toString(array) + ": " +  StreamApiMethods.sumOfEvenNumbers(array));
        System.out.println("Сумма чётных чисел в пустом массиве: " +  StreamApiMethods.sumOfEvenNumbers(new int[]{}));

        System.out.println("\nПреобразование строк в map из " + strings + ": " +  StreamApiMethods.stringsToMap(strings));
        System.out.println("Преобразование строк в map из пустого списка: " +  StreamApiMethods.stringsToMap(emptyStrings));
    }
}
