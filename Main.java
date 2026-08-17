import java.awt.*;
import javax.swing.*;

public class Main extends JFrame {

    private JTextField nameField;
    private JTextField amountField;
    private JTextField categoryField;
    private JTextArea displayArea;

    public Main() {

        setTitle("Smart Expense Tracker");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
    }

    private void createGUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("SMART EXPENSE TRACKER");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        inputPanel.add(new JLabel("Expense Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);

        inputPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        inputPanel.add(categoryField);

        JButton addButton = new JButton("Add Expense");
        JButton clearButton = new JButton("Clear");

        inputPanel.add(addButton);
        inputPanel.add(clearButton);

        mainPanel.add(inputPanel, BorderLayout.CENTER);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addExpense());
        clearButton.addActionListener(e -> clearFields());

        setContentPane(mainPanel);
    }

    private void addExpense() {

        try {

            String name = nameField.getText();
            String amountText = amountField.getText();
            String category = categoryField.getText();

            if (name.isEmpty() || amountText.isEmpty() || category.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields!"
                );
                return;
            }

            double amount = Double.parseDouble(amountText);

            displayArea.append(
                    "Expense: " + name +
                    " | Amount: ₹" + amount +
                    " | Category: " + category +
                    "\n"
            );

            clearFields();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid amount!"
            );
        }
    }

    private void clearFields() {

        nameField.setText("");
        amountField.setText("");
        categoryField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Main app = new Main();

            app.setVisible(true);
        });
    }
}