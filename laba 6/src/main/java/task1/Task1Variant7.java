package task1;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Locale;

/**
 * Лабораторна робота №6. Завдання 1. Варіант 7.
 * Калькулятор площі та периметра геометричних фігур (квадрат, прямокутник, коло).
 */
public class Task1Variant7 extends JFrame {
    private final JComboBox<String> figureComboBox;
    private final JLabel param1Label;
    private final JTextField param1Field;
    private final JLabel param2Label;
    private final JTextField param2Field;
    private final JButton calculateButton;
    private final JLabel resultLabel;

    public Task1Variant7() {
        super("Завдання 1 (Варіант 7) — Калькулятор площі та периметра");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(460, 290);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(new EmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Вибір фігури
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.4;
        mainPanel.add(new JLabel("Оберіть фігуру:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        figureComboBox = new JComboBox<>(new String[]{"Квадрат", "Прямокутник", "Коло"});
        mainPanel.add(figureComboBox, gbc);

        // Параметр 1
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.4;
        param1Label = new JLabel("Сторона a:");
        mainPanel.add(param1Label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        param1Field = new JTextField();
        mainPanel.add(param1Field, gbc);

        // Параметр 2
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.4;
        param2Label = new JLabel("Сторона b:");
        mainPanel.add(param2Label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        param2Field = new JTextField();
        mainPanel.add(param2Field, gbc);

        // Кнопка розрахунку
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 6, 8, 6);
        calculateButton = new JButton("Розрахувати");
        calculateButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        mainPanel.add(calculateButton, gbc);

        // Мітка результату
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(6, 6, 6, 6);
        resultLabel = new JLabel("Результат: введіть параметри та натисніть «Розрахувати»", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        resultLabel.setForeground(new Color(25, 65, 130));
        mainPanel.add(resultLabel, gbc);

        setContentPane(mainPanel);

        // Події
        figureComboBox.addActionListener(e -> updateFieldsState());
        calculateButton.addActionListener(this::calculateAction);

        updateFieldsState();
    }

    private void updateFieldsState() {
        String selected = (String) figureComboBox.getSelectedItem();
        if ("Квадрат".equals(selected)) {
            param1Label.setText("Сторона a:");
            param1Field.setEnabled(true);
            param2Label.setText("Другий параметр (не потрібний):");
            param2Field.setText("");
            param2Field.setEnabled(false);
        } else if ("Прямокутник".equals(selected)) {
            param1Label.setText("Сторона a:");
            param1Field.setEnabled(true);
            param2Label.setText("Сторона b:");
            param2Field.setEnabled(true);
        } else if ("Коло".equals(selected)) {
            param1Label.setText("Радіус r:");
            param1Field.setEnabled(true);
            param2Label.setText("Другий параметр (не потрібний):");
            param2Field.setText("");
            param2Field.setEnabled(false);
        }
        resultLabel.setText("Результат: введіть параметри та натисніть «Розрахувати»");
    }

    private void calculateAction(ActionEvent e) {
        String selected = (String) figureComboBox.getSelectedItem();
        try {
            double val1 = parsePositiveDouble(param1Field.getText(), param1Label.getText());
            double area;
            double perimeter;

            if ("Квадрат".equals(selected)) {
                area = val1 * val1;
                perimeter = 4 * val1;
                resultLabel.setText(String.format(Locale.US,
                        "<html>Площа S = %.2f &nbsp;|&nbsp; Периметр P = %.2f</html>", area, perimeter));
            } else if ("Прямокутник".equals(selected)) {
                double val2 = parsePositiveDouble(param2Field.getText(), param2Label.getText());
                area = val1 * val2;
                perimeter = 2 * (val1 + val2);
                resultLabel.setText(String.format(Locale.US,
                        "<html>Площа S = %.2f &nbsp;|&nbsp; Периметр P = %.2f</html>", area, perimeter));
            } else if ("Коло".equals(selected)) {
                area = Math.PI * val1 * val1;
                perimeter = 2 * Math.PI * val1;
                resultLabel.setText(String.format(Locale.US,
                        "<html>Площа S = %.2f &nbsp;|&nbsp; Довжина кола L = %.2f</html>", area, perimeter));
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Помилка введення даних",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private double parsePositiveDouble(String text, String fieldName) {
        String cleanField = fieldName.replace(":", "");
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Поле «" + cleanField + "» не може бути порожнім!");
        }
        double value;
        try {
            value = Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Некоректне числове значення у полі «" + cleanField + "»!");
        }
        if (Double.isNaN(value) || Double.isInfinite(value) || value <= 0) {
            throw new IllegalArgumentException("Значення у полі «" + cleanField + "» повинно бути додатним (> 0)!");
        }
        return value;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task1Variant7().setVisible(true));
    }
}
