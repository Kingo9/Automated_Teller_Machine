package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class Deposit extends JFrame implements ActionListener  {

    JLabel dep_text;
    JTextField dep_amount;
    JButton deposit, back, fhundred, thousand, fthousand;
    String pinnum;

    Deposit(String pinnum) {

        setLayout(null);

        this.pinnum = pinnum;

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT );
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0, 900,900);
        add(image);


        dep_text = new JLabel("Enter the amount you want to deposit");
        dep_text.setBounds(190, 300, 300, 20);
        dep_text.setFont(new Font("System", Font.BOLD, 16));
        dep_text.setForeground(Color.WHITE);
        image.add(dep_text);

        dep_amount = new JTextField();
        dep_amount.setBounds(190, 350, 300, 25);
        image.add(dep_amount);

        deposit = new JButton("Deposit");
        deposit.setBounds(365, 485,140,30);
        deposit.addActionListener(this);
        image.add(deposit);

        back = new JButton("Back");
        back.setBounds(365,520,140,30);
        back.addActionListener(this);
        image.add(back);

        fhundred = new JButton("Add 500");
        fhundred.setBounds(165, 450, 140, 30);
        fhundred.addActionListener(this);
        image.add(fhundred);

        thousand = new JButton("Add 1000");
        thousand.setBounds(165, 485, 140, 30);
        thousand.addActionListener(this);
        image.add(thousand);



        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);

        setVisible(true);


    }


    @Override
    public void actionPerformed(ActionEvent ae) {

        String amount = dep_amount.getText().trim();
        Date date = new Date();
        int curramount = 0;

        if (ae.getSource() == fhundred) {

            try {
                if (!amount.isEmpty()) {
                    curramount = Integer.parseInt(amount);

                }
                curramount += 500;
                dep_amount.setText(String.valueOf(curramount));
            }
            catch (NumberFormatException ne) {

                JOptionPane.showMessageDialog(null, "Please Enter a numeric value");
            }
        }

        if (ae.getSource() == thousand) {

            try {
                    if (!amount.isEmpty()) {
                        curramount = Integer.parseInt(amount);
                    }

                    curramount += 1000;
                    dep_amount.setText(String.valueOf(curramount));
            }
            catch (NumberFormatException ne) {

                JOptionPane.showMessageDialog(null, "Please Enter a numeric value");
            }

        }

        if (ae.getSource() == deposit) {

            try {
                Connect c = new Connect();

                String query = "insert into bank values('"+pinnum+"', '"+date+"', '"+amount+"', 'deposit')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs." +amount+ " deposited successfully");
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }

        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnum).setVisible(true);

        }

    }

    public static void main(String[] args) {

        new Deposit("");
    }
}
