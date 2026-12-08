import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        try (BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            System.out.println("=== Завдання 1 (Варіант 5) ===");
            
            File file1 = requestExistingInputFile(consoleReader, "Введіть шлях до першого вхідного файлу: ");
            File file2 = requestExistingInputFile(consoleReader, "Введіть шлях до другого вхідного файлу: ");

            Set<String> words1 = readAndExtractWords(file1);
            Set<String> words2 = readAndExtractWords(file2);

            List<String> sortedList1 = new ArrayList<>(words1);
            Collections.sort(sortedList1);

            List<String> sortedList2 = new ArrayList<>(words2);
            Collections.sort(sortedList2);

            System.out.println("\nВідсортовані слова з першого файлу (" + file1.getName() + "):");
            System.out.println(sortedList1.isEmpty() ? "(немає слів)" : String.join(", ", sortedList1));

            System.out.println("\nВідсортовані слова з другого файлу (" + file2.getName() + "):");
            System.out.println(sortedList2.isEmpty() ? "(немає слів)" : String.join(", ", sortedList2));

            Set<String> commonWords = new TreeSet<>(words1);
            commonWords.retainAll(words2);

            System.out.println();
            OutputFileConfig outConfig = requestOutputFile(consoleReader, "Введіть шлях до вихідного файлу для спільних слів: ");
            
            if (outConfig != null) {
                try (BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(outConfig.file, outConfig.append), StandardCharsets.UTF_8))) {
                    for (String word : commonWords) {
                        writer.write(word);
                        writer.newLine();
                    }
                }
                System.out.println("Успішно записано " + commonWords.size() + " спільних слів у файл: " + outConfig.file.getPath());
            } else {
                System.out.println("Запис у файл скасовано користувачем.");
            }

        } catch (IOException e) {
            System.err.println("Помилка вводу-виводу: " + e.getMessage());
        }
    }

    private static File requestExistingInputFile(BufferedReader console, String prompt) throws IOException {
        while (true) {
            System.out.print(prompt);
            String path = console.readLine();
            if (path == null) {
                throw new IOException("Ввід перервано.");
            }
            path = path.trim();
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                return file;
            }
            System.out.println("Помилка: файл '" + path + "' не знайдено або це каталог. Спробуйте ще раз.");
        }
    }

    private static Set<String> readAndExtractWords(File file) throws IOException {
        Set<String> words = new HashSet<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Відкидаємо пробіли та розділові знаки (: ; " та інші нелітерні/нецифрові символи)
                String[] tokens = line.split("[\\s:;\".,!?()\\[\\]{}<>\\-—_/+*=~`@#$%^&|\\\\]+");
                for (String token : tokens) {
                    if (!token.isEmpty()) {
                        words.add(token.toLowerCase(Locale.ROOT));
                    }
                }
            }
        }
        return words;
    }

    private static class OutputFileConfig {
        File file;
        boolean append;

        OutputFileConfig(File file, boolean append) {
            this.file = file;
            this.append = append;
        }
    }

    private static OutputFileConfig requestOutputFile(BufferedReader console, String prompt) throws IOException {
        while (true) {
            System.out.print(prompt);
            String path = console.readLine();
            if (path == null) {
                throw new IOException("Ввід перервано.");
            }
            path = path.trim();
            if (path.isEmpty()) {
                System.out.println("Шлях не може бути порожнім.");
                continue;
            }
            File file = new File(path);
            if (!file.exists()) {
                System.out.print("Файл '" + path + "' не існує. Створити його? (y/n): ");
                String ans = console.readLine();
                if (ans != null && (ans.trim().equalsIgnoreCase("y") || ans.trim().equalsIgnoreCase("так") || ans.trim().equalsIgnoreCase("т"))) {
                    File parent = file.getParentFile();
                    if (parent != null && !parent.exists()) {
                        parent.mkdirs();
                    }
                    if (file.createNewFile()) {
                        return new OutputFileConfig(file, false);
                    } else {
                        System.out.println("Не вдалося створити файл. Спробуйте інший шлях.");
                    }
                } else {
                    System.out.print("Бажаєте ввести інший шлях? (y/n): ");
                    String retry = console.readLine();
                    if (retry == null || !(retry.trim().equalsIgnoreCase("y") || retry.trim().equalsIgnoreCase("так"))) {
                        return null;
                    }
                }
            } else {
                System.out.print("Файл вже існує. Оберіть режим запису (1 - перезаписати, 2 - дописати в кінець): ");
                String mode = console.readLine();
                boolean append = mode != null && mode.trim().equals("2");
                return new OutputFileConfig(file, append);
            }
        }
    }
}
