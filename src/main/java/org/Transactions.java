package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Transactions extends JFrame implements ActionListener {

    JLabel image, transac;
    JButton deposit, withdrawal, fastcash, min_statement, balance_enq, pin_change, exit;
    String pinnum;


    Transactions (String pinnum) {

        this.pinnum = pinnum;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(0,0, 900,900);
        add(image);

        transac = new JLabel("Please Select your Transaction");
        transac.setBounds(215,300, 300,35);
        transac.setFont(new Font("Raleway", Font.BOLD, 16));
        transac.setForeground(Color.WHITE);
        image.add(transac);

        deposit = new JButton("Deposit");
        deposit.setBounds(165, 415, 140, 30);
        deposit.addActionListener(this);
        image.add(deposit);

        withdrawal = new JButton("Cash Withdrawal");
        withdrawal.setBounds(365,415, 140, 30);
        withdrawal.addActionListener(this);
        image.add(withdrawal);

        fastcash = new JButton("Fast Cash");
        fastcash.setBounds(165, 450, 140, 30);
        fastcash.addActionListener(this);
        image.add(fastcash);

        min_statement = new JButton("Mini Statement");
        min_statement.setBounds(365,450, 140, 30);
        min_statement.addActionListener(this);
        image.add(min_statement);

        balance_enq = new JButton("Balance Enquiry");
        balance_enq.setBounds(165, 485, 140, 30);
        balance_enq.addActionListener(this);
        image.add(balance_enq);

        pin_change = new JButton("Change PIN");
        pin_change.setBounds(365,485, 140, 30);
        pin_change.addActionListener(this);
        image.add(pin_change);

        exit = new JButton("Exit");
        exit.setBounds(365, 520, 140, 30);
        exit.addActionListener(this);
        image.add(exit);



        setSize(900, 900);
        setLocation(300,0);
        setUndecorated(true);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == exit) {

           System.exit(0);

        }

        else if (ae.getSource() == deposit) {

            setVisible(false);
            new Deposit(pinnum).setVisible(true);

        }

        else if (ae.getSource() == withdrawal) {

            setVisible(false);
            new Withdrawal(pinnum).setVisible(true);
        }

        else if (ae.getSource() == balance_enq) {

            setVisible(false);
            new BalanceEnquiry(pinnum).setVisible(true);

        }

        else if (ae.getSource() == fastcash) {

            setVisible(false);
            new FastCash(pinnum).setVisible(true);

        }

        else if (ae.getSource() == pin_change) {

            setVisible(false);
            new PinChange(pinnum).setVisible(true);

        }

        else if (ae.getSource() == min_statement) {

            new MiniStatement(pinnum).setVisible(true);

        }

    }

    public static void main(String[] args) {

        new Transactions("");
    }
}
