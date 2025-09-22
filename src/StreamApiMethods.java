
import java.util.*;
import java.util.stream.Collectors;

class EmptyCollectionException extends Exception {
    public EmptyCollectionException(String message) {
        super(message);
    }
}

public class StreamApiMethods {
    public static double average(List<Integer> numbers) {
        return numbers.stream()
                .mapToDouble(Integer::doubleValue)
                .average()
                .orElse(0.0);
    }

    public static List<String> toUpperCaseWithPrefix(List<String> strings) {
        return strings.stream()
                .map(s -> "_new_" + s.toUpperCase())
                .collect(Collectors.toList());
    }

    public static List<Integer> squaresOfUniqueElements(List<Integer> numbers) {
        return numbers.stream()
                .collect(Collectors.groupingBy(
                        n -> n,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    public static <T> T lastElement(Collection<T> collection) throws EmptyCollectionException {
        return collection.stream()
                .reduce((first, second) -> second)
                .orElseThrow(() -> new EmptyCollectionException("Коллекция пуста"));
    }

    public static int sumOfEvenNumbers(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .sum();
    }

    public static Map<Character, String> stringsToMap(List<String> strings) {
        return strings.stream()
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toMap(
                        s -> s.charAt(0),
                        s -> s.substring(1),
                        (v1, v2) -> v1,
                        LinkedHashMap::new
                ));
    }
}