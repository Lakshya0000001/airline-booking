import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class expt12 extends JFrame implements ActionListener {
    JTextField tf1, tf2, result;
    JButton add, sub, mul, div;

    public expt12() {
        setTitle("Simple Calculator");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("First Number:"));
        tf1 = new JTextField();
        add(tf1);

        add(new JLabel("Second Number:"));
        tf2 = new JTextField();
        add(tf2);

        add = new JButton("Add");
        sub = new JButton("Subtract");
        mul = new JButton("Multiply");
        div = new JButton("Divide");

        add(add);
        add(sub);
        add(mul);
        add(div);

        add(new JLabel("Result:"));
        result = new JTextField();
        result.setEditable(false);
        add(result);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(tf1.getText());
            double n2 = Double.parseDouble(tf2.getText());
            double res = 0;

            if(e.getSource() == add)
                res = n1 + n2;
            else if(e.getSource() == sub)
                res = n1 - n2;
            else if(e.getSource() == mul)
                res = n1 * n2;
            else if(e.getSource() == div)
                res = n2 != 0 ? n1 / n2 : Double.NaN;

            result.setText(String.valueOf(res));
        } catch(NumberFormatException ex) {
            result.setText("Invalid input");
        }
    }

    public static void main(String[] args) {
        expt12 calc = new expt12();
        calc.setVisible(true);
    }
}

