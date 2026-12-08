package task3;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.Comparator;
import java.util.List;

/**
 * Лабораторна робота №6. Завдання 3. Варіант 7.
 * Облік книг у бібліотеці (JMenuBar, JTable, DefaultTableModel, додавання, видалення, сортування).
 */
public class Task3Variant7 extends JFrame {
    private final DefaultTableModel tableModel;
    private final JTable booksTable;
    private final TableRowSorter<DefaultTableModel> rowSorter;

    private final JTextField idField;
    private final JTextField titleField;
    private final JTextField authorField;
    private final JTextField yearField;
    private final JCheckBox availableCheckBox;

    public Task3Variant7() {
        super("Завдання 3 (Варіант 7) — Облік книг у бібліотеці");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(820, 500);
        setLocationRelativeTo(null);

        // Створення меню
        setJMenuBar(createMainMenuBar());

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(new EmptyBorder(10, 12, 10, 12));

        // Модель таблиці
        String[] columns = {"ID", "Назва книги", "Автор", "Рік видання", "Наявність"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0 || columnIndex == 3) return Integer.class;
                if (columnIndex == 4) return Boolean.class;
                return String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // дозволяємо змінювати наявність прапорцем безпосередньо в таблиці
            }
        };

        // Початкові тестові дані
        seedInitialData();

        booksTable = new JTable(tableModel);
        booksTable.setRowHeight(24);
        booksTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        booksTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        booksTable.getColumnModel().getColumn(1).setPreferredWidth(250);
        booksTable.getColumnModel().getColumn(2).setPreferredWidth(200);
        booksTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        booksTable.getColumnModel().getColumn(4).setPreferredWidth(90);

        rowSorter = new TableRowSorter<>(tableModel);
        rowSorter.setComparator(0, Comparator.comparingInt(a -> (Integer) a));
        rowSorter.setComparator(3, Comparator.comparingInt(a -> (Integer) a));
        booksTable.setRowSorter(rowSorter);

        JScrollPane scrollPane = new JScrollPane(booksTable);
        scrollPane.setBorder(new TitledBorder("Каталог книг бібліотеки"));
        rootPanel.add(scrollPane, BorderLayout.CENTER);

        // Нижня панель додавання та видалення записів
        JPanel controlPanel = new JPanel(new BorderLayout(8, 8));
        controlPanel.setBorder(new TitledBorder("Керування записами"));

        JPanel inputGrid = new JPanel(new GridLayout(2, 5, 8, 4));
        inputGrid.add(new JLabel("ID:"));
        inputGrid.add(new JLabel("Назва книги:"));
        inputGrid.add(new JLabel("Автор:"));
        inputGrid.add(new JLabel("Рік видання:"));
        inputGrid.add(new JLabel("Наявність:"));

        idField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();
        availableCheckBox = new JCheckBox("В наявності", true);

        inputGrid.add(idField);
        inputGrid.add(titleField);
        inputGrid.add(authorField);
        inputGrid.add(yearField);
        inputGrid.add(availableCheckBox);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 2));
        JButton addButton = new JButton("Додати книгу");
        JButton deleteButton = new JButton("Видалити обране");

        buttonsPanel.add(addButton);
        buttonsPanel.add(deleteButton);

        controlPanel.add(inputGrid, BorderLayout.CENTER);
        controlPanel.add(buttonsPanel, BorderLayout.SOUTH);

        rootPanel.add(controlPanel, BorderLayout.SOUTH);
        setContentPane(rootPanel);

        // Обробники кнопок
        addButton.addActionListener(e -> addBook());
        deleteButton.addActionListener(e -> deleteSelectedBook());
    }

    private JMenuBar createMainMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Меню «Файл»
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem clearAllItem = new JMenuItem("Очистити таблицю / Очистити все");
        JMenuItem exitItem = new JMenuItem("Вихід");

        clearAllItem.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Ви дійсно бажаєте очистити всі записи таблиці?",
                    "Підтвердження очищення",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                tableModel.setRowCount(0);
            }
        });

        exitItem.addActionListener(e -> dispose());

        fileMenu.add(clearAllItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // Меню «Сортування»
        JMenu sortMenu = new JMenu("Сортування");
        JMenuItem sortByAuthorItem = new JMenuItem("За автором (А–Я)");
        JMenuItem sortByYearAscItem = new JMenuItem("За роком видання (за зростанням)");
        JMenuItem sortByYearDescItem = new JMenuItem("За роком видання (за спаданням)");
        JMenuItem resetSortItem = new JMenuItem("Скинути сортування");

        sortByAuthorItem.addActionListener(e ->
                rowSorter.setSortKeys(List.of(new RowSorter.SortKey(2, SortOrder.ASCENDING))));
        sortByYearAscItem.addActionListener(e ->
                rowSorter.setSortKeys(List.of(new RowSorter.SortKey(3, SortOrder.ASCENDING))));
        sortByYearDescItem.addActionListener(e ->
                rowSorter.setSortKeys(List.of(new RowSorter.SortKey(3, SortOrder.DESCENDING))));
        resetSortItem.addActionListener(e -> rowSorter.setSortKeys(null));

        sortMenu.add(sortByAuthorItem);
        sortMenu.add(sortByYearAscItem);
        sortMenu.add(sortByYearDescItem);
        sortMenu.addSeparator();
        sortMenu.add(resetSortItem);

        // Меню «Довідка»
        JMenu helpMenu = new JMenu("Довідка");
        JMenuItem aboutItem = new JMenuItem("Про програму");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Лабораторна робота №6 — Завдання 3 (Варіант 7)\n" +
                "Тема: Облік книг у бібліотеці (Swing JTable та JMenuBar)\n" +
                "Автор: Мельник Євгеній, студент 241б групи",
                "Про програму",
                JOptionPane.INFORMATION_MESSAGE
        ));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(sortMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    private void seedInitialData() {
        tableModel.addRow(new Object[]{1, "Кобзар", "Тарас Шевченко", 1840, true});
        tableModel.addRow(new Object[]{2, "Тіні забутих предків", "Михайло Коцюбинський", 1911, true});
        tableModel.addRow(new Object[]{3, "Лісова пісня", "Леся Українка", 1912, false});
        tableModel.addRow(new Object[]{4, "Енеїда", "Іван Котляревський", 1798, true});
        tableModel.addRow(new Object[]{5, "Effective Java", "Joshua Bloch", 2018, true});
    }

    private void addBook() {
        try {
            String idText = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String yearText = yearField.getText().trim();

            if (idText.isEmpty() || title.isEmpty() || author.isEmpty() || yearText.isEmpty()) {
                throw new IllegalArgumentException("Усі текстові поля повинні бути заповнені!");
            }

            int id = Integer.parseInt(idText);
            if (id <= 0) {
                throw new IllegalArgumentException("ID повинен бути додатним цілим числом!");
            }

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if ((int) tableModel.getValueAt(i, 0) == id) {
                    throw new IllegalArgumentException("Книга з ID = " + id + " вже існує у таблиці!");
                }
            }

            int year = Integer.parseInt(yearText);
            if (year < 1000 || year > 2026) {
                throw new IllegalArgumentException("Введіть коректний рік видання (1000–2026)!");
            }

            boolean available = availableCheckBox.isSelected();
            tableModel.addRow(new Object[]{id, title, author, year, available});

            // Очищення полів після додавання
            idField.setText("");
            titleField.setText("");
            authorField.setText("");
            yearField.setText("");
            availableCheckBox.setSelected(true);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID та Рік видання повинні бути цілими числами!",
                    "Помилка формату", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Помилка введення", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedBook() {
        int selectedViewRow = booksTable.getSelectedRow();
        if (selectedViewRow == -1) {
            JOptionPane.showMessageDialog(this, "Оберіть рядок у таблиці для видалення!",
                    "Попередження", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = booksTable.convertRowIndexToModel(selectedViewRow);
        tableModel.removeRow(modelRow);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task3Variant7().setVisible(true));
    }
}
