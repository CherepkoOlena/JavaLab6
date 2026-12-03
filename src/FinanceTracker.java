import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FinanceTracker extends JFrame {
    private DefaultTableModel model;
    private JLabel balanceLabel;

    public FinanceTracker() {
        setTitle("Особистий фінансовий трекер");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));


        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem statsItem = new JMenuItem("Вивантажити статистику");
        JMenuItem clearItem = new JMenuItem("Очистити таблицю");
        JMenuItem exitItem = new JMenuItem("Вихід");
        fileMenu.add(statsItem);
        fileMenu.add(clearItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Довідка");
        JMenuItem aboutItem = new JMenuItem("Про програму");
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);


        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField dateField = new JTextField("03.12.2026", 8);
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"Дохід", "Витрата"});
        JTextField categoryField = new JTextField("Продукти", 10);
        JTextField amountField = new JTextField(7);
        JTextField commentField = new JTextField(10);
        JButton addBtn = new JButton("Додати");
        JButton delBtn = new JButton("Видалити рядок");

        inputPanel.add(new JLabel("Дата:"));
        inputPanel.add(dateField);
        inputPanel.add(typeBox);
        inputPanel.add(new JLabel("Категорія:"));
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Сума:"));
        inputPanel.add(amountField);
        inputPanel.add(new JLabel("Коментар:"));
        inputPanel.add(commentField);
        inputPanel.add(addBtn);
        inputPanel.add(delBtn);

        add(inputPanel, BorderLayout.NORTH);


        String[] columns = {"Дата", "Тип", "Категорія", "Сума", "Коментар"};
        model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel();
        balanceLabel = new JLabel("Поточний баланс: 0.00 грн");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bottomPanel.add(balanceLabel);
        add(bottomPanel, BorderLayout.SOUTH);



        addBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount <= 0) throw new NumberFormatException();

                model.addRow(new Object[]{
                    dateField.getText(),
                    typeBox.getSelectedItem(),
                    categoryField.getText(),
                    amount,
                    commentField.getText()
                });
                amountField.setText("");
                commentField.setText("");
                updateBalance();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Введіть коректну додатну суму!", "Помилка", JOptionPane.ERROR_MESSAGE);
            }
        });


        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                model.removeRow(row);
                updateBalance();
            } else {
                JOptionPane.showMessageDialog(this, "Оберіть рядок у таблиці для видалення.");
            }
        });


        clearItem.addActionListener(e -> {
            model.setRowCount(0);
            updateBalance();
        });

        statsItem.addActionListener(e -> {
            double income = 0, expense = 0;
            for (int i = 0; i < model.getRowCount(); i++) {
                String type = model.getValueAt(i, 1).toString();
                double val = Double.parseDouble(model.getValueAt(i, 3).toString());
                if (type.equals("Дохід")) income += val;
                else expense += val;
            }
            JOptionPane.showMessageDialog(this,
                String.format("Загальні доходи: %.2f грн\nЗагальні витрати: %.2f грн\nБаланс: %.2f грн",
                income, expense, (income - expense)),
                "Статистика", JOptionPane.INFORMATION_MESSAGE);
        });

        exitItem.addActionListener(e -> System.exit(0));

        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Особистий фінансовий трекер v1.0\nАвтор: Студентка факультету комп'ютерних наук",
            "Про програму", JOptionPane.INFORMATION_MESSAGE));
    }


    private void updateBalance() {
        double balance = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            String type = model.getValueAt(i, 1).toString();
            double amount = Double.parseDouble(model.getValueAt(i, 3).toString());
            if (type.equals("Дохід")) {
                balance += amount;
            } else {
                balance -= amount;
            }
        }
        balanceLabel.setText(String.format("Поточний баланс: %.2f грн", balance));
        
        if (balance > 0) {
            balanceLabel.setForeground(new Color(0, 150, 0)); // Темно-зелений
        } else if (balance < 0) {
            balanceLabel.setForeground(Color.RED);
        } else {
            balanceLabel.setForeground(Color.BLACK);
        }
    }

    public static void main(String[] args) {
        new FinanceTracker().setVisible(true);
    }
}