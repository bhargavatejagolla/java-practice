import java.awt.*;
import java.awt.event.*;

public class Calculator1 extends Frame implements ActionListener {
    int num1 = 0, num2 = 0, result = 0;
    char operator;
    TextField tf;

    Calculator1() {
        tf = new TextField();
        add(tf, BorderLayout.NORTH);

        Panel p = new Panel();
        p.setLayout(new GridLayout(4, 4, 5, 5)); // 4x4 grid with gaps

        String buttons[] = {
                "7", "8", "9", "+",
                "4", "5", "6", "-",
                "1", "2", "3", "*",
                "C", "0", "=", "/"
        };

        for (int i = 0; i < buttons.length; i++) {
            Button b = new Button(buttons[i]);
            b.addActionListener(this);
            p.add(b);
        }

        add(p, BorderLayout.CENTER);
        setTitle("MY Calculator");
        setSize(300, 350);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        // If number button clicked
        if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            tf.setText(tf.getText() + s);
        }

        // Clear
        else if (s.equals("C")) {
            tf.setText("");
            num1 = num2 = result = 0;
        }

        // Equals button
        else if (s.equals("=")) {
            try {
                num2 = Integer.parseInt(tf.getText());
                switch (operator) {
                    case '+':
                        result = num1 + num2;
                        break;
                    case '-':
                        result = num1 - num2;
                        break;
                    case '*':
                        result = num1 * num2;
                        break;
                    case '/':
                        if (num2 == 0)
                            throw new ArithmeticException("Cannot divide by zero");
                        result = num1 / num2;
                        break;
                    case '%':
                        if (num2 == 0)
                            throw new ArithmeticException("Cannot divide by zero");
                        result = num1 % num2;
                        break;
                    default:
                        break;
                }
                tf.setText(String.valueOf(result));
            } catch (ArithmeticException ex) {
                tf.setText(ex.getMessage());
            } catch (Exception ex) {
                tf.setText("Error: " + ex.getMessage());
            }
        } else {
            try {
                num1 = Integer.parseInt(tf.getText());
                operator = s.charAt(0);
                tf.setText("");

            } catch (Exception ex) {
                tf.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new Calculator1();
    }
}
