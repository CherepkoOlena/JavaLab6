import javax.swing.*;
import java.awt.*;

public class CVBuilder extends JFrame {

    public CVBuilder() {
        setTitle("Конструктор резюме (CV Builder)");
        setSize(450, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        JPanel topPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();


        JPanel langPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JCheckBox uaCheck = new JCheckBox("Українська", true);
        JCheckBox enCheck = new JCheckBox("Англійська");
        JCheckBox plCheck = new JCheckBox("Польська");
        langPanel.add(uaCheck);
        langPanel.add(enCheck);
        langPanel.add(plCheck);


        JPanel eduPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JRadioButton bachelorRadio = new JRadioButton("Бакалавр", true);
        JRadioButton masterRadio = new JRadioButton("Магістр");
        ButtonGroup eduGroup = new ButtonGroup();
        eduGroup.add(bachelorRadio);
        eduGroup.add(masterRadio);
        eduPanel.add(bachelorRadio);
        eduPanel.add(masterRadio);

        topPanel.add(new JLabel("ПІБ:"));
        topPanel.add(nameField);
        topPanel.add(new JLabel("Телефон / Email:"));
        topPanel.add(phoneField);
        topPanel.add(new JLabel("Володіння мовами:"));
        topPanel.add(langPanel);
        topPanel.add(new JLabel("Рівень освіти:"));
        topPanel.add(eduPanel);
        topPanel.add(new JLabel("Досвід роботи та навички:"));
        topPanel.add(new JLabel("")); // Порожня клітинка для вирівнювання

        add(topPanel, BorderLayout.NORTH);


        JTextArea expArea = new JTextArea();
        expArea.setLineWrap(true);
        expArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(expArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(scrollPane, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel();
        JButton createBtn = new JButton("Сформувати резюме");
        JButton resetBtn = new JButton("Скинути поля");
        bottomPanel.add(createBtn);
        bottomPanel.add(resetBtn);
        add(bottomPanel, BorderLayout.SOUTH);


        createBtn.addActionListener(e -> {
            String languages = "";
            if (uaCheck.isSelected()) languages += "Українська ";
            if (enCheck.isSelected()) languages += "Англійська ";
            if (plCheck.isSelected()) languages += "Польська ";
            if (languages.isEmpty()) languages = "Не вказано";

            String education = bachelorRadio.isSelected() ? "Бакалавр" : "Магістр";

            String cvText = "=== РЕЗЮМЕ ===\n\n" +
                    "ПІБ: " + nameField.getText() + "\n" +
                    "Контакти: " + phoneField.getText() + "\n" +
                    "Освіта: " + education + "\n" +
                    "Мови: " + languages + "\n\n" +
                    "Досвід роботи:\n" + expArea.getText();


            JDialog dialog = new JDialog(this, "Готове резюме", true);
            dialog.setSize(350, 350);
            dialog.setLocationRelativeTo(this);

            JTextArea preview = new JTextArea(cvText);
            preview.setEditable(false);
            preview.setMargin(new Insets(10, 10, 10, 10));
            dialog.add(new JScrollPane(preview));
            dialog.setVisible(true);
        });


        resetBtn.addActionListener(e -> {
            nameField.setText("");
            phoneField.setText("");
            uaCheck.setSelected(false);
            enCheck.setSelected(false);
            plCheck.setSelected(false);
            bachelorRadio.setSelected(true);
            expArea.setText("");
        });
    }

    public static void main(String[] args) {
        new CVBuilder().setVisible(true);
    }
}