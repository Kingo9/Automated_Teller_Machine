package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {


    JButton b1, b2, b3;
    JTextField t1;
    JPasswordField t2;


    public Login() {

        setTitle("Automated Teller Machine");
        setLayout(null);
        getContentPane().setBackground(Color.white);

        ImageIcon I1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = I1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon I3 = new ImageIcon(i2);

        JLabel pic1 = new JLabel(I3);
        add(pic1);
        pic1.setBounds(120, 15, 100, 100);

        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(230, 40, 400, 40);
        add(text);

        JLabel Cardno = new JLabel("Card No:");
        Cardno.setFont(new Font("Raleway", Font.BOLD, 26));
        Cardno.setBounds(150, 160, 150, 30);
        add(Cardno);

        t1 = new JTextField();
        t1.setBounds(300, 160, 220, 30);
        t1.setFont(new Font("Arial",Font.BOLD,14));
        add(t1);

        JLabel pass = new JLabel("Pin:");
        pass.setFont(new Font("Raleway", Font.BOLD, 26));
        pass.setBounds(150, 220, 150, 30);
        add(pass);

        t2 = new JPasswordField();
        t2.setBounds(300, 220, 220, 30);
        t1.setFont(new Font("Arial",Font.BOLD,14));
        add(t2);

        b1 = new JButton("Login");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(300, 280,100,30);
        b1.addActionListener(this);
        add(b1);

         b2 = new JButton("Clear");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(420, 280,100,30);
        b2.addActionListener(this);
        add(b2);

         b3 = new JButton("Sign Up");
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
        b3.setBounds(300, 330,220,30);
        b3.addActionListener(this);
        add(b3);

        setSize(800,480);
        setVisible(true);
        setLocation(350, 200);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {


        } else if (e.getSource() == b2) {

            t1.setText("");
            t2.setText("");


        } else if (e.getSource() == b3) {
            setVisible(false);
           new SignUp().setVisible(true);

        }

    }

    public static void main(String[] args) {

        new Login();

    }

}
