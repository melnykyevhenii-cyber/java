import task1.Task1Variant7;
import task2.Task2Variant7;
import task3.Task3Variant7;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Scanner;

/**
 * Головне меню запуску завдань Лабораторної роботи №6 (Варіант 7).
 * Підтримує вибір завдання через графічне вікно або з клавіатури у консолі.
 */
public class MainLauncher {
    public static void main(String[] args) {
        if (args.length > 0) {
            launchByChoice(args[0].trim());
            return;
        }

        SwingUtilities.invokeLater(() -> {
            JFrame launcher = new JFrame("Лабораторна робота №6 — Варіант 7 (Мельник Євгеній)");
            launcher.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            launcher.setSize(460, 270);
            launcher.setLocationRelativeTo(null);
            launcher.setResizable(false);

            JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
            panel.setBorder(new EmptyBorder(18, 20, 18, 20));

            JLabel header = new JLabel("Оберіть завдання для запуску (Варіант 7):", SwingConstants.CENTER);
            header.setFont(new Font("SansSerif", Font.BOLD, 14));
            panel.add(header);

            JButton btn1 = new JButton("1. Завдання 1 — Калькулятор площі та периметра фігур");
            JButton btn2 = new JButton("2. Завдання 2 — Онлайн-замовлення квитків у кіно");
            JButton btn3 = new JButton("3. Завдання 3 — Облік книг у бібліотеці");

            btn1.addActionListener(e -> new Task1Variant7().setVisible(true));
            btn2.addActionListener(e -> new Task2Variant7().setVisible(true));
            btn3.addActionListener(e -> new Task3Variant7().setVisible(true));

            panel.add(btn1);
            panel.add(btn2);
            panel.add(btn3);

            launcher.setContentPane(panel);
            launcher.setVisible(true);
        });

        // Паралельний консольний вибір з клавіатури
        new Thread(() -> {
            try (Scanner scanner = new Scanner(System.in)) {
                while (true) {
                    System.out.println("\n=== Лабораторна робота №6 (Варіант 7) ===");
                    System.out.println("1 - Завдання 1 (Калькулятор площі та периметра фігур)");
                    System.out.println("2 - Завдання 2 (Онлайн-замовлення квитків у кіно)");
                    System.out.println("3 - Завдання 3 (Облік книг у бібліотеці)");
                    System.out.println("0 - Вихід");
                    System.out.print("Ваш вибір: ");
                    if (!scanner.hasNextLine()) break;
                    String choice = scanner.nextLine().trim();
                    if ("0".equals(choice)) {
                        System.exit(0);
                    }
                    launchByChoice(choice);
                }
            }
        }, "ConsoleMenuThread").start();
    }

    private static void launchByChoice(String choice) {
        switch (choice) {
            case "1":
                SwingUtilities.invokeLater(() -> new Task1Variant7().setVisible(true));
                break;
            case "2":
                SwingUtilities.invokeLater(() -> new Task2Variant7().setVisible(true));
                break;
            case "3":
                SwingUtilities.invokeLater(() -> new Task3Variant7().setVisible(true));
                break;
            default:
                System.out.println("Невідомий пункт меню. Введіть 1, 2, 3 або 0.");
        }
    }
}
