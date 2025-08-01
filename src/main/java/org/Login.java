package org;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {


    JButton login, clear, signup;
    JTextField cardnumfield;
    JPasswordField pinfield;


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

        cardnumfield = new JTextField();
        cardnumfield.setBounds(300, 160, 220, 30);
        cardnumfield.setFont(new Font("Arial",Font.BOLD,14));
        add(cardnumfield);

        JLabel pass = new JLabel("Pin:");
        pass.setFont(new Font("Raleway", Font.BOLD, 26));
        pass.setBounds(150, 220, 150, 30);
        add(pass);

        pinfield = new JPasswordField();
        pinfield.setBounds(300, 220, 220, 30);
        pinfield.setFont(new Font("Arial",Font.BOLD,14));
        add(pinfield);

        login = new JButton("Login");
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.setBounds(300, 280,100,30);
        login.addActionListener(this);
        add(login);

        clear = new JButton("Clear");
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setBounds(420, 280,100,30);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("Sign Up");
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.setBounds(300, 330,220,30);
        signup.addActionListener(this);
        add(signup);

        setSize(800,480);
        setVisible(true);
        setLocation(350, 200);

    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == login) {

            Connect c = new Connect();
            String cardnum = cardnumfield.getText();
            String pinnum = pinfield.getText();

            String query = "select * from login where Card_Num = '"+cardnum+"' and Pin = '"+pinnum+"'";

            try {

                ResultSet rs = c.s.executeQuery(query);
                if (rs.next()) {

                    setVisible(false);
                    new Transactions(pinnum).setVisible(true);
                }
                else {

                    JOptionPane.showMessageDialog(null, "Entered data is incorrect");
                }

            }
            catch (Exception e) {

                System.out.println(e);

            }


        } else if (ae.getSource() == clear) {

            cardnumfield.setText("");
            pinfield.setText("");


        } else if (ae.getSource() == signup) {
            setVisible(false);
           new SignUp().setVisible(true);

        }

    }

    public static void main(String[] args) {

        new Login();

    }

}
