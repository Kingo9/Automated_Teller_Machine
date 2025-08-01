package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
//        setUndecorated(true);

        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent ae) {



        if (ae.getSource() == back) {

            setVisible(false);
            new Transactions(pinnum).setVisible(true);
        }

    }

    public static void main(String[] args) {

        new FastCash("");
    }
}
