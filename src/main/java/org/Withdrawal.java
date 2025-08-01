package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.*;

public class Withdrawal extends JFrame implements ActionListener  {

    JLabel with_text;
    JTextField with_amount;
    JButton withdraw, back, fhundred, thousand, fthousand;
    String pinnum;

    Withdrawal(String pinnum) {

        setLayout(null);

        this.pinnum = pinnum;

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT );
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0, 900,900);
        add(image);


        with_text = new JLabel("Enter the amount you want to withdraw");
        with_text.setBounds(190, 300, 300, 20);
        with_text.setFont(new Font("System", Font.BOLD, 16));
        with_text.setForeground(Color.WHITE);
        image.add(with_text);

        with_amount = new JTextField();
        with_amount.setBounds(190, 350, 300, 25);
        image.add(with_amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(365, 485,140,30);
        withdraw.addActionListener(this);
        image.add(withdraw);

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

        String amount = with_amount.getText().trim();
        Date date = new Date();
        int curramount = 0;

        if (ae.getSource() == fhundred) {

            try {
                if (!amount.isEmpty()) {
                    curramount = Integer.parseInt(amount);

                }
                curramount += 500;
                with_amount.setText(String.valueOf(curramount));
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
                with_amount.setText(String.valueOf(curramount));
            }
            catch (NumberFormatException ne) {

                JOptionPane.showMessageDialog(null, "Please Enter a numeric value");
            }

        }

        if (ae.getSource() == withdraw) {

            try {

                if (amount.isEmpty()) {

                    JOptionPane.showMessageDialog(null,"Enter amount you want to Withdraw");
                    return;
                }

                int withdrawamount = Integer.parseInt(amount);

                Connect c = new Connect();

                String query1 = "Select SUM(amount + 0) FROM bank WHERE pin = '"+pinnum+"' AND type_of_transac = 'Deposit'";
                ResultSet rs1 = c.s.executeQuery(query1);
                int totaldeposits = 0;

                if (rs1.next()) {

                    totaldeposits = rs1.getInt(1);
                }

                String query2 = "Select SUM(amount + 0) FROM bank WHERE pin = '"+pinnum+"' AND type_of_transac = 'Withdraw'";
                ResultSet rs2 = c.s.executeQuery(query2);
                int totalwithdrawals = 0;

                if (rs2.next()) {

                    totalwithdrawals = rs2.getInt(1);
                }

                int balance = totaldeposits - totalwithdrawals;

                if (balance < withdrawamount) {

                    JOptionPane.showMessageDialog(null, "Insufficient balance. Available balance: Rs. " + balance);
                    return;
                }

                String query = "insert into bank values('"+pinnum+"', '"+date+"', '"+amount+"', 'Withdraw')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs." +amount+ " Withdrawal successful");
                with_amount.setText("");
            }
            catch (NumberFormatException ne) {
                System.out.println(ne);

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

        new Withdrawal("");
    }
}


