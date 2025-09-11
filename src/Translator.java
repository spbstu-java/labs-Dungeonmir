import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Translator {
    public static class InvalidFileFormatException extends Exception {
        public InvalidFileFormatException(String message) {
            super(message);
        }
    }

    public static class FileReadException extends Exception {
        public FileReadException(String message) {
            super(message);
        }
    }
    private final Map<String, String> dictionary = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public void loadDictionary(String filePath) throws FileReadException, InvalidFileFormatException {
        Path path;
        try {
            path = Paths.get(filePath);

            if (!Files.exists(path)) {
                throw new FileReadException("File does not exist: " + filePath);
            }

            if (!Files.isReadable(path)) {
                throw new FileReadException("File is not readable: " + filePath);
            }
        } catch (InvalidPathException e) {
            throw new FileReadException("Invalid file path: " + filePath + " (" + e.getMessage() + ")");
        }

        try (var lines = Files.lines(path)) {
            List<String> invalidLines = new ArrayList<>();
            int[] lineNumber = {0};
            lines.forEach(line -> {
                lineNumber[0]++;
                line = line.strip();
                if (line.isEmpty() || line.startsWith("#")) {
                    return;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length != 2 || parts[0].isBlank() || parts[1].isBlank()) {
                    invalidLines.add("Wrong format, line " + lineNumber[0] +
                            ": missing '|' separator or empty word / translation");
                    return;
                }
                dictionary.put(parts[0].strip(), parts[1].strip());
            });
            if (!invalidLines.isEmpty()) {
                throw new InvalidFileFormatException(String.join("; ", invalidLines));
            }
        } catch (IOException e) {
            throw new FileReadException("Error reading file: " + filePath + " (" + e.getMessage() + ")");
        }
    }

    public String translate(String input) {
        if (input == null || input.isBlank()) {
            return input;
        }

        List<String> words = new ArrayList<>();
        StringBuilder currentWord = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                currentWord.append(c);
            } else {
                if (!currentWord.isEmpty()) {
                    words.add(currentWord.toString());
                    currentWord.setLength(0);
                }
                words.add(String.valueOf(c));
            }
        }
        if (!currentWord.isEmpty()) {
            words.add(currentWord.toString());
        }


        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);

            if (word.length() == 1 && !Character.isLetterOrDigit(word.charAt(0))) {
                result.append(word);
                continue;
            }

            String longestMatch = null;
            String translation = null;
            int maxLength = 0;
            int phraseWords = 0;

            for (int j = i; j < words.size(); j++) {
                StringBuilder phrase = new StringBuilder();
                for (int k = i; k <= j; k++) {
                    phrase.append(words.get(k));
                }
                String phraseStr = phrase.toString().toLowerCase();
                if (dictionary.containsKey(phraseStr) && phraseStr.length() > maxLength) {
                    maxLength = phraseStr.length();
                    longestMatch = phraseStr;
                    translation = dictionary.get(phraseStr);
                    phraseWords = j - i + 1;
                }
            }

            if (longestMatch != null) {
                result.append(translation);
                i += phraseWords - 1;
            } else {
                result.append(word);
            }
        }

        return result.toString();
    }
}