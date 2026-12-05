
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class CalculatorUI extends JFrame {

    // Connect calculation logic
    private CalculatorLogic logic = new CalculatorLogic();

    private JTextField display;

    private double firstNumber = 0;
    private String operator = "";
    private boolean newNumber = true;

    public CalculatorUI() {

        setTitle("Professional Calculator");
        setSize(380, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setLayout(new BorderLayout(10, 10));

        // Display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);

        add(display, BorderLayout.NORTH);

        // Button Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 8, 8));
        panel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "+/-", "0", ".", "+",
            "C", "%", "DEL", "="
        };

        for (String text : buttons) {

            JButton button = new JButton(text);

            button.setFont(
                new Font("Arial", Font.BOLD, 20)
            );

            button.setFocusPainted(false);

            if (text.equals("=")) {
                button.setBackground(new Color(22, 163, 74));
                button.setForeground(Color.WHITE);
            }
            else if ("+-*/".contains(text)) {
                button.setBackground(new Color(37, 99, 235));
                button.setForeground(Color.WHITE);
            }
            else {
                button.setBackground(new Color(226, 232, 240));
                button.setForeground(Color.BLACK);
            }

            button.addActionListener(
                e -> handleInput(text)
            );

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Handle button clicks
    private void handleInput(String input) {

        if (input.matches("[0-9]")) {

            if (newNumber || display.getText().equals("0")) {
                display.setText(input);
                newNumber = false;
            }
            else {
                display.setText(display.getText() + input);
            }

        }

        else if (input.equals(".")) {

            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            }
            else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }

        }

        else if (input.equals("C")) {
            clearCalculator();
        }

        else if (input.equals("DEL")) {

            if (!newNumber && display.getText().length() > 1) {
                display.setText(
                    display.getText().substring(
                        0, display.getText().length() - 1
                    )
                );
            }
            else {
                display.setText("0");
                newNumber = true;
            }

        }

        else if (input.equals("+/-")) {

            double value = Double.parseDouble(display.getText());

            display.setText(format(-value));

        }

        else if (input.equals("%")) {

            double value = Double.parseDouble(display.getText());

            display.setText(format(value / 100));

        }

        else if (input.equals("=")) {
            calculateResult();
        }

        else {
            selectOperator(input);
        }
    }

    // Select mathematical operator
    private void selectOperator(String selectedOperator) {

        try {

            if (!operator.isEmpty() && !newNumber) {
                calculateResult();
            }

            if (display.getText().equals("Error")) {
                return;
            }

            firstNumber = Double.parseDouble(display.getText());

            operator = selectedOperator;
            newNumber = true;

        }
        catch (Exception e) {
            display.setText("Error");
            clearCalculator();
        }
    }

    // Calculate using CalculatorLogic class
    private void calculateResult() {

        if (operator.isEmpty()) {
            return;
        }

        try {

            double secondNumber =
                Double.parseDouble(display.getText());

            double result = logic.calculate(
                firstNumber,
                secondNumber,
                operator
            );

            display.setText(format(result));

            firstNumber = result;
            operator = "";
            newNumber = true;

        }
        catch (Exception e) {

            display.setText("Error");

            firstNumber = 0;
            operator = "";
            newNumber = true;
        }
    }

    // Clear calculator
    private void clearCalculator() {

        display.setText("0");

        firstNumber = 0;
        operator = "";

        newNumber = true;
    }

    // Format decimal result
    private String format(double value) {

        if (!Double.isFinite(value)) {
            return "Error";
        }

        return new DecimalFormat("0.##########").format(value);
    }
}
