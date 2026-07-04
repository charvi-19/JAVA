import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SimpleCalculator extends JFrame implements ActionListener {
    private JTextField display;
    private StringBuilder currentInput;
    private double result;
    private String operator;

    public SimpleCalculator() {
        setTitle("Simple Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null);

        currentInput = new StringBuilder();
        result = 0;
        operator = "";

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(this);
            buttonPanel.add(btn);
            if (text.equals("C")) {
                // Fill the last row with empty labels for alignment
                for (int i = 0; i < 3; i++) buttonPanel.add(new JLabel());
            }
        }

        setLayout(new BorderLayout(5, 5));
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.matches("[0-9]") || cmd.equals(".")) {
            currentInput.append(cmd);
            display.setText(currentInput.toString());
        } else if (cmd.matches("[+\\-*/]")) {
            if (currentInput.length() > 0) {
                result = Double.parseDouble(currentInput.toString());
                currentInput.setLength(0);
            }
            operator = cmd;
        } else if (cmd.equals("=")) {
            if (operator.isEmpty() || currentInput.length() == 0) return;
            double operand = Double.parseDouble(currentInput.toString());
            switch (operator) {
                case "+": result += operand; break;
                case "-": result -= operand; break;
                case "*": result *= operand; break;
                case "/": result = operand == 0 ? 0 : result / operand; break;
            }
            display.setText(String.valueOf(result));
            currentInput.setLength(0);
            operator = "";
        } else if (cmd.equals("C")) {
            currentInput.setLength(0);
            result = 0;
            operator = "";
            display.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleCalculator().setVisible(true);
        });
    }
}