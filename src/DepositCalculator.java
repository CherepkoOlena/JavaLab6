import javax.swing.*;
import java.awt.*;

public class DepositCalculator extends JFrame {

    public DepositCalculator() {
        setTitle("Депозитний калькулятор");
        setSize(380, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Вікно по центру екрана


        setLayout(new GridLayout(5, 2, 5, 5));

        JTextField amountField = new JTextField();
        JTextField rateField = new JTextField();
        JTextField monthsField = new JTextField();
        JButton calcButton = new JButton("Обчислити дохід");
        JLabel resultLabel = new JLabel("Прибуток: 0.00 грн");


        add(new JLabel(" Сума вкладу (грн):"));
        add(amountField);

        add(new JLabel(" Річна ставка (%):"));
        add(rateField);

        add(new JLabel(" Термін (місяців):"));
        add(monthsField);

        add(calcButton);
        add(resultLabel);


        calcButton.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                double rate = Double.parseDouble(rateField.getText());
                double months = Double.parseDouble(monthsField.getText());

                if (amount <= 0 || rate < 0 || months <= 0) {
                    JOptionPane.showMessageDialog(this, "Числа мають бути більшими за нуль!", "Помилка", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double profit = amount * (rate / 100.0) * (months / 12.0);
                resultLabel.setText(String.format("Прибуток: %.2f грн", profit));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Введіть коректні числові дані!", "Помилка вводу", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        new DepositCalculator().setVisible(true);
    }
}