package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Завдання 2. Варіант 14.
 * Заданий файл з текстом англійською мовою. Виділити всі різні слова.
 * Для кожного слова підрахувати частоту його входжень.
 * Слова, що відрізняються регістром літер, вважати різними.
 * Використовувати клас HashMap.
 */
public class Task2Variant14 {
    private static final Path DEFAULT_INPUT_PATH = Paths.get("data", "english_text.txt");
    private static final Pattern WORD_PATTERN = Pattern.compile("[A-Za-z]+(?:'[A-Za-z]+)*");

    public static void main(String[] args) {
        Path inputPath = args.length > 0 ? Paths.get(args[0]) : DEFAULT_INPUT_PATH;

        if (!Files.exists(inputPath)) {
            System.err.println("Вхідний файл не знайдено: " + inputPath.toAbsolutePath());
            return;
        }

        HashMap<String, Integer> wordFrequencies = countWordFrequencies(inputPath);

        System.out.println("=== ЗАВДАННЯ 2 (ВАРІАНТ 14): ЧАСТОТА СЛІВ У ФАЙЛІ ===");
        System.out.println("Файл: " + inputPath.toAbsolutePath());
        System.out.println("Усього різних слів (з урахуванням регістру): " + wordFrequencies.size());
        System.out.println("--------------------------------------------------");

        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(wordFrequencies.entrySet());
        sortedEntries.sort(Map.Entry.<String, Integer>comparingByValue().reversed()
                .thenComparing(Map.Entry::getKey));

        for (Map.Entry<String, Integer> entry : sortedEntries) {
            System.out.printf("%-20s : %d%n", entry.getKey(), entry.getValue());
        }
    }

    public static HashMap<String, Integer> countWordFrequencies(Path filePath) {
        HashMap<String, Integer> frequencies = new HashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = WORD_PATTERN.matcher(line);
                while (matcher.find()) {
                    String word = matcher.group();
                    frequencies.put(word, frequencies.getOrDefault(word, 0) + 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Помилка під час читання файлу: " + e.getMessage());
        }

        return frequencies;
    }
}
