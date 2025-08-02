package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.sql.ResultSet;

public class FastCash extends JFrame implements ActionListener {

    JButton hundred, fhundred, thousand, twothousand, fthousand, tthousand, back;
    String pinnum;

    FastCash(String pinnum) {

        this.pinnum = pinnum;

        setLayout(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);


        JLabel fcash = new JLabel("SELECT WITHDRAWAL AMOUNT");
        fcash.setBounds(215,300,300,35);
        fcash.setFont(new Font("SYSTEM",Font.BOLD,16));
        fcash.setForeground(Color.WHITE);
        image.add(fcash);

        hundred = new JButton("Rs. 100");
        hundred.setBounds(165, 415, 140, 30);
        hundred.addActionListener(this);
        image.add(hundred);

        fhundred = new JButton("Rs. 500");
        fhundred.setBounds(365,415, 140, 30);
        fhundred.addActionListener(this);
        image.add(fhundred);

        thousand = new JButton("Rs. 1000");
        thousand.setBounds(165, 450, 140, 30);
        thousand.addActionListener(this);
        image.add(thousand);

        twothousand = new JButton("Rs. 2000");
        twothousand.setBounds(365,450, 140, 30);
        twothousand.addActionListener(this);
        image.add(twothousand);

        fthousand = new JButton("Rs. 5000");
        fthousand.setBounds(165, 485, 140, 30);
        fthousand.addActionListener(this);
        image.add(fthousand);

        tthousand = new JButton("Rs. 10000");
        tthousand.setBounds(365,485, 140, 30);
        tthousand.addActionListener(this);
        image.add(tthousand);

        back = new JButton("Back");
        back.setBounds(365, 520, 140, 30);
        back.addActionListener(this);
        image.add(back);



        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);

        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent ae) {

        Date date = new Date();

        if (ae.getSource() == back) {

            setVisible(false);
            new Transactions(pinnum).setVisible(true);
        }
        else {

            String amount = ((JButton)ae.getSource()).getText().substring(4);
            Connect c = new Connect();

            try {

                String query = "SELECT * FROM bank WHERE pin = '"+pinnum+"'";
                ResultSet rs = c.s.executeQuery(query);
                int balance = 0;
                while (rs.next()) {
                    String type = rs.getString("type_of_transac");
                    int transAmount = Integer.parseInt(rs.getString("amount"));  // ✅ always fetch from "amount" column

                    if (type.equalsIgnoreCase("Deposit")) {
                        balance += transAmount;
                    } else {
                        balance -= transAmount;
                    }

                }

                if (balance < Integer.parseInt(amount)) {

                    JOptionPane.showMessageDialog(null,"Insufficient Balance");
                }
                else {

                    String query1 = "insert into bank values('"+pinnum+"', '"+date+"', '"+amount+"', 'Withdraw')";
                    c.s.executeUpdate(query1);
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Withdrawn successfully");
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

    }

    public static void main(String[] args) {

        new FastCash("");
    }
}
