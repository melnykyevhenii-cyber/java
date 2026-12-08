package task2;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Лабораторна робота №6. Завдання 2. Варіант 7.
 * Форма онлайн-замовлення квитків у кіно.
 */
public class Task2Variant7 extends JFrame {
    private static final int BASE_TICKET_PRICE = 150;
    private static final int EVENING_SURCHARGE = 40;
    private static final int POPCORN_PRICE = 95;
    private static final int DRINK_PRICE = 55;
    private static final int GLASSES_3D_PRICE = 35;

    private final JComboBox<String> movieComboBox;
    private final JRadioButton morningRadio;
    private final JRadioButton dayRadio;
    private final JRadioButton eveningRadio;
    private final ButtonGroup sessionGroup;

    private final JCheckBox popcornCheck;
    private final JCheckBox drinkCheck;
    private final JCheckBox glasses3DCheck;

    private final JTextField ticketCountField;
    private final JLabel previewTotalLabel;

    public Task2Variant7() {
        super("Завдання 2 (Варіант 7) — Онлайн-замовлення квитків у кіно");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(new EmptyBorder(14, 16, 14, 16));

        // Заголовок
        JLabel titleLabel = new JLabel("Бронювання та купівля квитків у кінотеатр", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        rootPanel.add(titleLabel, BorderLayout.NORTH);

        // Центральна панель із GridBagLayout
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // 1. Вибір фільму
        JPanel moviePanel = new JPanel(new BorderLayout(8, 0));
        moviePanel.setBorder(new TitledBorder("Фільм"));
        movieComboBox = new JComboBox<>(new String[]{
                "Дюна: Частина друга (IMAX)",
                "Інтерстеллар (Спецпоказ)",
                "Оппенгеймер",
                "Людина-павук: Крізь Всесвіт",
                "Матриця: Перезавантаження"
        });
        moviePanel.add(new JLabel("Оберіть стрічку:"), BorderLayout.WEST);
        moviePanel.add(movieComboBox, BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(moviePanel, gbc);

        // 2. Вибір сеансу (JRadioButton + ButtonGroup)
        JPanel sessionPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        sessionPanel.setBorder(new TitledBorder("Час сеансу (базова ціна 150 грн)"));
        morningRadio = new JRadioButton("Ранок (10:00)", true);
        dayRadio = new JRadioButton("День (14:30)");
        eveningRadio = new JRadioButton("Вечір (20:00, +40 грн)");

        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(dayRadio);
        sessionGroup.add(eveningRadio);

        sessionPanel.add(morningRadio);
        sessionPanel.add(dayRadio);
        sessionPanel.add(eveningRadio);

        gbc.gridy = 1;
        formPanel.add(sessionPanel, gbc);

        // 3. Додаткові опції (JCheckBox)
        JPanel extrasPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        extrasPanel.setBorder(new TitledBorder("Додатково до кожного квитка"));
        popcornCheck = new JCheckBox("Попкорн (+95 грн)");
        drinkCheck = new JCheckBox("Напій (+55 грн)");
        glasses3DCheck = new JCheckBox("3D-окуляри (+35 грн)");

        extrasPanel.add(popcornCheck);
        extrasPanel.add(drinkCheck);
        extrasPanel.add(glasses3DCheck);

        gbc.gridy = 2;
        formPanel.add(extrasPanel, gbc);

        // 4. Кількість квитків та попередня вартість
        JPanel countPanel = new JPanel(new GridBagLayout());
        countPanel.setBorder(new TitledBorder("Параметри замовлення"));
        GridBagConstraints cGbc = new GridBagConstraints();
        cGbc.insets = new Insets(4, 6, 4, 6);
        cGbc.fill = GridBagConstraints.HORIZONTAL;

        cGbc.gridx = 0;
        cGbc.gridy = 0;
        cGbc.weightx = 0.4;
        countPanel.add(new JLabel("Кількість квитків (1–20):"), cGbc);

        cGbc.gridx = 1;
        cGbc.weightx = 0.2;
        ticketCountField = new JTextField("1", 5);
        countPanel.add(ticketCountField, cGbc);

        cGbc.gridx = 2;
        cGbc.weightx = 0.4;
        previewTotalLabel = new JLabel("До сплати: 150 грн", SwingConstants.RIGHT);
        previewTotalLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        previewTotalLabel.setForeground(new Color(0, 115, 50));
        countPanel.add(previewTotalLabel, cGbc);

        gbc.gridy = 3;
        formPanel.add(countPanel, gbc);

        rootPanel.add(formPanel, BorderLayout.CENTER);

        // Нижня панель з кнопками
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton resetButton = new JButton("Скинути");
        JButton buyButton = new JButton("Купити");
        buyButton.setFont(new Font("SansSerif", Font.BOLD, 13));

        buttonPanel.add(resetButton);
        buttonPanel.add(buyButton);
        rootPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(rootPanel);

        // Динамічне оновлення попередньої суми
        morningRadio.addActionListener(e -> updatePreviewPrice());
        dayRadio.addActionListener(e -> updatePreviewPrice());
        eveningRadio.addActionListener(e -> updatePreviewPrice());
        popcornCheck.addActionListener(e -> updatePreviewPrice());
        drinkCheck.addActionListener(e -> updatePreviewPrice());
        glasses3DCheck.addActionListener(e -> updatePreviewPrice());
        ticketCountField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updatePreviewPrice(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updatePreviewPrice(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updatePreviewPrice(); }
        });

        resetButton.addActionListener(e -> resetForm());
        buyButton.addActionListener(e -> processPurchase());
    }

    private int getSingleTicketPrice() {
        int price = BASE_TICKET_PRICE;
        if (eveningRadio.isSelected()) {
            price += EVENING_SURCHARGE;
        }
        if (popcornCheck.isSelected()) {
            price += POPCORN_PRICE;
        }
        if (drinkCheck.isSelected()) {
            price += DRINK_PRICE;
        }
        if (glasses3DCheck.isSelected()) {
            price += GLASSES_3D_PRICE;
        }
        return price;
    }

    private void updatePreviewPrice() {
        try {
            int count = Integer.parseInt(ticketCountField.getText().trim());
            if (count >= 1 && count <= 20) {
                int total = getSingleTicketPrice() * count;
                previewTotalLabel.setText("До сплати: " + total + " грн");
                previewTotalLabel.setForeground(new Color(0, 115, 50));
            } else {
                previewTotalLabel.setText("Кількість: 1–20");
                previewTotalLabel.setForeground(Color.RED);
            }
        } catch (NumberFormatException ex) {
            previewTotalLabel.setText("Невірна кількість");
            previewTotalLabel.setForeground(Color.RED);
        }
    }

    private void resetForm() {
        movieComboBox.setSelectedIndex(0);
        morningRadio.setSelected(true);
        popcornCheck.setSelected(false);
        drinkCheck.setSelected(false);
        glasses3DCheck.setSelected(false);
        ticketCountField.setText("1");
        updatePreviewPrice();
    }

    private void processPurchase() {
        int count;
        try {
            count = Integer.parseInt(ticketCountField.getText().trim());
            if (count < 1 || count > 20) {
                throw new IllegalArgumentException("Кількість квитків повинна бути цілим числом від 1 до 20!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Введіть коректну цілу кількість квитків!",
                    "Помилка введення", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Помилка введення", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String movie = (String) movieComboBox.getSelectedItem();
        String session = morningRadio.isSelected() ? "Ранок (10:00)"
                : dayRadio.isSelected() ? "День (14:30)"
                : "Вечір (20:00) [націнка +40 грн]";

        List<String> extras = new ArrayList<>();
        if (popcornCheck.isSelected()) extras.add("Попкорн (+95 грн)");
        if (drinkCheck.isSelected()) extras.add("Напій (+55 грн)");
        if (glasses3DCheck.isSelected()) extras.add("3D-окуляри (+35 грн)");
        String extrasText = extras.isEmpty() ? "Немає" : String.join(", ", extras);

        int unitPrice = getSingleTicketPrice();
        int totalPrice = unitPrice * count;
        String orderTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));

        String ticketText =
                "=========================================\n" +
                "        ЕЛЕКТРОННИЙ КВИТОК У КІНО         \n" +
                "=========================================\n" +
                "Дата оформлення : " + orderTime + "\n" +
                "Фільм           : " + movie + "\n" +
                "Сеанс           : " + session + "\n" +
                "Додаткові опції : " + extrasText + "\n" +
                "Кількість       : " + count + " шт.\n" +
                "Ціна за 1 квиток: " + unitPrice + " грн\n" +
                "-----------------------------------------\n" +
                "ЗАГАЛЬНА СУМА   : " + totalPrice + " грн\n" +
                "=========================================\n" +
                "Приємного перегляду!";

        showTicketDialog(ticketText);
    }

    private void showTicketDialog(String ticketText) {
        JDialog dialog = new JDialog(this, "Електронний квиток", true);
        dialog.setSize(430, 330);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));

        JTextArea ticketArea = new JTextArea(ticketText);
        ticketArea.setEditable(false);
        ticketArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        ticketArea.setBorder(new EmptyBorder(10, 12, 10, 12));

        JButton closeBtn = new JButton("Закрити");
        closeBtn.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(closeBtn);

        dialog.add(new JScrollPane(ticketArea), BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task2Variant7().setVisible(true));
    }
}
