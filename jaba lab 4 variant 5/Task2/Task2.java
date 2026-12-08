import java.io.*;
import java.nio.charset.StandardCharsets;

public class Task2 {
    public static void main(String[] args) {
        try (BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            System.out.println("=== Завдання 2 (Варіант 5) ===");

            OutputFileConfig outConfig = requestOutputFile(consoleReader, "Введіть шлях до вихідного файлу: ");
            if (outConfig == null) {
                System.out.println("Роботу завершено без створення файлу.");
                return;
            }

            System.out.println("Вводьте текст для посимвольного запису у файл.");
            System.out.println("Для закінчення введіть 'END' (або '/exit') з нового рядка та натисніть Enter, або натисніть Ctrl+Z / Ctrl+D:");

            long charCount = 0;
            StringBuilder currentLine = new StringBuilder();
            try (BufferedWriter fileWriter = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(outConfig.file, outConfig.append), StandardCharsets.UTF_8))) {
                int ch;
                while ((ch = consoleReader.read()) != -1) {
                    if (ch == 0 || ch == 26) {
                        break;
                    }
                    char c = (char) ch;
                    if (c == '\n') {
                        String lineStr = currentLine.toString().replace("\r", "");
                        if (lineStr.equals("END") || lineStr.equals("/exit")) {
                            break;
                        }
                        for (int i = 0; i < currentLine.length(); i++) {
                            fileWriter.write(currentLine.charAt(i));
                            charCount++;
                        }
                        fileWriter.write('\n');
                        fileWriter.flush();
                        currentLine.setLength(0);
                    } else {
                        currentLine.append(c);
                    }
                }
                if (currentLine.length() > 0) {
                    String tail = currentLine.toString().replace("\r", "");
                    if (!tail.equals("END") && !tail.equals("/exit")) {
                        for (int i = 0; i < currentLine.length(); i++) {
                            fileWriter.write(currentLine.charAt(i));
                            charCount++;
                        }
                        fileWriter.flush();
                    }
                }
            }

            System.out.println("\nЗапис завершено. Записано символів: " + charCount + " у файл " + outConfig.file.getPath());

        } catch (IOException e) {
            System.err.println("Помилка вводу-виводу: " + e.getMessage());
        }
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