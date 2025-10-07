import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private double num1, num2, result;
    private String operator;

    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(45, 45, 45));

        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setBackground(new Color(30, 30, 30));
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 8, 8));
        buttonPanel.setBackground(new Color(45, 45, 45));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] buttons = {
            "C", "⌫", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "±", "0", ".", "="
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.addActionListener(this);
            button.setFont(new Font("Segoe UI", Font.BOLD, 20));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            
            if (text.matches("[0-9.]")) {
                button.setBackground(new Color(80, 80, 80));
                button.setForeground(Color.WHITE);
            } else if (text.matches("[+\\-*/%]")) {
                button.setBackground(new Color(255, 149, 0));
                button.setForeground(Color.WHITE);
            } else if (text.equals("=")) {
                button.setBackground(new Color(255, 149, 0));
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(new Color(165, 165, 165));
                button.setForeground(Color.BLACK);
            }
            
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setSize(350, 500);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        String current = display.getText();

        if (command.matches("[0-9]")) {
            display.setText(current.equals("0") ? command : current + command);
        } else if (command.equals(".")) {
            if (!current.contains(".")) {
                display.setText(current + ".");
            }
        } else if (command.equals("C")) {
            display.setText("0");
            num1 = num2 = result = 0;
            operator = null;
        } else if (command.equals("⌫")) {
            if (current.length() > 1) {
                display.setText(current.substring(0, current.length() - 1));
            } else {
                display.setText("0");
            }
        } else if (command.equals("±")) {
            if (!current.equals("0")) {
                if (current.startsWith("-")) {
                    display.setText(current.substring(1));
                } else {
                    display.setText("-" + current);
                }
            }
        } else if (command.equals("%")) {
            double value = Double.parseDouble(current);
            display.setText(String.valueOf(value / 100));
        } else if (command.matches("[+\\-*/]")) {
            if (!current.isEmpty()) {
                num1 = Double.parseDouble(current);
                operator = command;
                display.setText("0");
            }
        } else if (command.equals("=") && operator != null) {
            if (!current.isEmpty()) {
                num2 = Double.parseDouble(current);
                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": result = num2 != 0 ? num1 / num2 : Double.POSITIVE_INFINITY; break;
                }
                String resultStr = result % 1 == 0 ? String.valueOf((int)result) : String.valueOf(result);
                display.setText(resultStr.equals("Infinity") ? "Error" : resultStr);
                operator = null;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().setVisible(true));
    }
}