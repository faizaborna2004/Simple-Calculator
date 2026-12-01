import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField display;
    double num1, num2, result;
    String operator = "";

    Calculator() {
        setTitle("Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 25));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));

        String buttons[] = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","C","=","+",
                "x²","√","1/x","%"
        };

        for (String s : buttons) {
            JButton b = new JButton(s);
            b.addActionListener(this);
            panel.add(b);
        }

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String v = e.getActionCommand();

        if (v.matches("[0-9]")) {
            display.setText(display.getText() + v);
        }

        else if (v.equals("C")) {
            display.setText("");
            operator = "";
        }

        else if (v.equals("x²") || v.equals("√") || v.equals("1/x")) {

            if (display.getText().isEmpty()) return;

            double n = Double.parseDouble(display.getText());

            if (v.equals("x²"))
                result = n * n;

            else if (v.equals("√"))
                result = n < 0 ? 0 : Math.sqrt(n);

            else
                result = n == 0 ? 0 : 1 / n;

            display.setText(String.valueOf(result));
        }

        else if (v.equals("=")) {
            if (operator.isEmpty() || display.getText().isEmpty()) return;

            num2 = Double.parseDouble(display.getText());

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/": result = num2 == 0 ? 0 : num1 / num2; break;
                case "%": result = num1 % num2; break;
            }

            display.setText(String.valueOf(result));
            operator = "";
        }

        else {
            if (display.getText().isEmpty()) return;

            num1 = Double.parseDouble(display.getText());
            operator = v;
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}