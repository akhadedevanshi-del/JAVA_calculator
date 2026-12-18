
package default1;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

class calc implements ActionListener
{
    JFrame f1;
    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4;

    Font titleFont = new Font("Arial", Font.BOLD, 26);
    Font labelFont = new Font("Arial", Font.BOLD, 16);
    Font textFont = new Font("Arial", Font.PLAIN, 18);
    Font buttonFont = new Font("Arial", Font.BOLD, 22);

    Color background = new Color(230, 230, 250);
    Color darkBlue = new Color(75, 0, 130);
    Color buttonColor = new Color(147, 112, 219);

    public calc()
    {
        f1 = new JFrame("Calculator");

        f1.setSize(500, 480);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(null);
        f1.getContentPane().setBackground(background);
        f1.setLocationRelativeTo(null);

        // Heading
        l1 = new JLabel("----- CALCULATOR -----");
        l1.setBounds(100, 25, 300, 45);
        l1.setFont(titleFont);
        l1.setForeground(darkBlue);
        l1.setHorizontalAlignment(SwingConstants.CENTER);

        // First number
        l2 = new JLabel("First Number");
        l2.setBounds(65, 105, 150, 30);
        l2.setFont(labelFont);
        l2.setForeground(darkBlue);

        t1 = new JTextField();
        t1.setBounds(220, 100, 210, 40);
        t1.setFont(textFont);

        // Second number
        l3 = new JLabel("Second Number");
        l3.setBounds(65, 170, 150, 30);
        l3.setFont(labelFont);
        l3.setForeground(darkBlue);

        t2 = new JTextField();
        t2.setBounds(220, 165, 210, 40);
        t2.setFont(textFont);

        // Operation buttons
        b1 = new JButton("+");
        b1.setBounds(55, 240, 80, 55);

        b2 = new JButton("-");
        b2.setBounds(155, 240, 80, 55);

        b3 = new JButton("*");
        b3.setBounds(255, 240, 80, 55);

        b4 = new JButton("/");
        b4.setBounds(355, 240, 80, 55);

        // Button styling
        JButton[] buttons = {b1, b2, b3, b4};

        for(JButton b : buttons)
        {
            b.setFont(buttonFont);
            b.setBackground(buttonColor);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setOpaque(true);
            b.setBorderPainted(false);
            b.addActionListener(this);
        }

        // Result
        l4 = new JLabel("Result");
        l4.setBounds(65, 340, 150, 35);
        l4.setFont(labelFont);
        l4.setForeground(darkBlue);

        t3 = new JTextField();
        t3.setBounds(220, 335, 210, 45);
        t3.setFont(textFont);
        t3.setEditable(false);
        t3.setBackground(Color.WHITE);

        // Adding components
        f1.add(l1);
        f1.add(l2);
        f1.add(t1);
        f1.add(l3);
        f1.add(t2);
        f1.add(b1);
        f1.add(b2);
        f1.add(b3);
        f1.add(b4);
        f1.add(l4);
        f1.add(t3);

        f1.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        try
        {
            String a = t1.getText();
            String b = t2.getText();

            int x = Integer.parseInt(a);
            int y = Integer.parseInt(b);

            int z;
            double d;

            if(e.getSource() == b1)
            {
                z = x + y;
                t3.setText(String.valueOf(z));
            }
            else if(e.getSource() == b2)
            {
                z = x - y;
                t3.setText(String.valueOf(z));
            }
            else if(e.getSource() == b3)
            {
                z = x * y;
                t3.setText(String.valueOf(z));
            }
            else if(e.getSource() == b4)
            {
                if(y == 0)
                {
                    t3.setText("Cannot divide by zero");
                }
                else
                {
                    d = (double)x / y;
                    t3.setText(String.valueOf(d));
                }
            }
        }
        catch(NumberFormatException ex)
        {
            t3.setText("Enter valid numbers!");
        }
    }
}

public class calc2
{
    public static void main(String[] args)
    {
        new calc();
    }
}
