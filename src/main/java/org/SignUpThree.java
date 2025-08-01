package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.CompactNumberFormat;
import java.util.Random;

public class SignUpThree extends JFrame implements ActionListener {

    JLabel l1, type, card_num, cnumber, card_detail, pin_num,pnumber, pin_detail, services;
    JRadioButton type1, type2, type3, type4;
    ButtonGroup acc_type;
    JCheckBox c1, c2, c3, c4, c5, c6, c7, c8;
    JButton submit, cancel;
    String formno;

    SignUpThree(String formno) {


        setSize(800, 800);
        setLocation(350,40);
        setTitle("Account Details");

        setLayout(null);

        this.formno = formno;

        l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 30));
        l1.setBounds(240, 50, 400, 40);
        add(l1);

        type = new JLabel("Account Type : ");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(80, 140, 200, 30);
        add(type);

        type1 = new JRadioButton("Savings Acoount");
        type1.setBackground(Color.WHITE);
        type1.setBounds(150, 180, 200, 30);
        type1.setFont(new Font("Raleway", Font.BOLD, 16));
        add(type1);

        type2 = new JRadioButton("Current Acoount");
        type2.setBackground(Color.WHITE);
        type2.setBounds(150, 210, 200, 30);
        type2.setFont(new Font("Raleway", Font.BOLD, 16));
        add(type2);

        type3 = new JRadioButton("Business Acoount");
        type3.setBackground(Color.WHITE);
        type3.setBounds(360, 180, 200, 30);
        type3.setFont(new Font("Raleway", Font.BOLD, 16));
        add(type3);

        type4 = new JRadioButton("Tympass Acoount");
        type4.setBackground(Color.WHITE);
        type4.setBounds(360, 210, 200, 30);
        type4.setFont(new Font("Raleway", Font.BOLD, 16));
        add(type4);

        acc_type = new ButtonGroup();
        acc_type.add(type1);
        acc_type.add(type2);
        acc_type.add(type3);
        acc_type.add(type4);
        acc_type.clearSelection();


        card_num = new JLabel("Card Number :");
        card_num.setFont(new Font("Raleway", Font.BOLD, 22));
        card_num.setBounds(80, 280, 160, 25);
        add(card_num);

        cnumber = new JLabel("XXXX - XXXX - XXXX - 4154");
        cnumber.setFont(new Font("Raleway", Font.BOLD, 22));
        cnumber.setBounds(260, 280, 300, 25);
        add(cnumber);

        card_detail = new JLabel("Yout 16 digit card number");
        card_detail.setFont(new Font("Raleway", Font.BOLD, 12));
        card_detail.setBounds(80, 305, 200, 15);
        add(card_detail);

        pin_num = new JLabel("Pin Number :");
        pin_num.setFont(new Font("Raleway", Font.BOLD, 22));
        pin_num.setBounds(80, 340, 150, 25);
        add(pin_num);

        pnumber = new JLabel("XXXX");
        pnumber.setFont(new Font("Raleway", Font.BOLD, 22));
        pnumber.setBounds(260, 340, 100, 25);
        add(pnumber);

        pin_detail = new JLabel("Yout 4 digit card number");
        pin_detail.setFont(new Font("Raleway", Font.BOLD, 12));
        pin_detail.setBounds(80, 365, 200, 15);
        add(pin_detail);

        services = new JLabel("Services Required : ");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setBounds(80, 415, 250, 30);
        add(services);

        c1 = new JCheckBox("ATM Card");
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBounds(150, 460,150, 25);
        add(c1);

        c2 = new JCheckBox("Pass Book");
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBounds(150, 500,150, 25);
        add(c2);

        c3 = new JCheckBox("Cheque Book");
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBounds(150, 540,150, 25);
        add(c3);

        c4 = new JCheckBox("Internet Banking");
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBounds(350, 460,150, 25);
        add(c4);

        c5 = new JCheckBox("Mobile Banking");
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBounds(350, 500,150, 25);
        add(c5);

        c6 = new JCheckBox("E - Statement");
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBounds(350, 540,150, 25);
        add(c6);

        c7 = new JCheckBox("I hereby declare that the above information are correct to the best of my knowledge");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleway", Font.BOLD, 14));
        c7.setBounds(80, 600,700, 18);
        add(c7);

        c8 = new JCheckBox("I Agree to the Terms & Conditions");
        c8.setBackground(Color.WHITE);
        c8.setFont(new Font("Raleway", Font.BOLD, 14));
        c8.setBounds(80, 630,300, 18);
        add(c8);

        submit = new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Raleway", Font.BOLD, 16));
        submit.setBounds(230, 680, 100, 30);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Raleway", Font.BOLD, 16));
        cancel.setBounds(430, 680, 100, 30);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == submit) {

            String acc_type = null;
            if (type1.isSelected()) {
                acc_type = "Savings Account";
            } else if (type2.isSelected()) {
                acc_type = "Current Account";
            } else if (type3.isSelected()) {
                acc_type = "Business Account";
            } else if (type4.isSelected()) {
                acc_type = "Tympass Account";
            }

            Random rm = new Random();
            String Cardnumber = "" + Math.abs((rm.nextLong() % 90000000L) + 4350649800000000L);

            String Pinnumber = "" + Math.abs((rm.nextLong() % 9000L) + 1000L);

            String facilities = "";
            if (c1.isSelected()) {
                facilities = facilities + "ATM Card, ";
            } if (c2.isSelected()) {
                facilities = facilities + "Pass Book, ";
            } if (c3.isSelected()) {
                facilities = facilities + "Cheque Book, ";
            } if (c4.isSelected()) {
                facilities = facilities + "Internet Banking, ";
            } if (c5.isSelected()) {
                facilities = facilities + "Mobile Banking, ";
            } if (c6.isSelected()) {
                facilities = facilities + "E - Statement, ";
            }

            try {
                if ( acc_type == null) {
                    JOptionPane.showMessageDialog(null, "Account Type can't be Empty");
                    return;
                }

                boolean anySelected = c1.isSelected() || c2.isSelected() || c3.isSelected()
                        || c4.isSelected() || c5.isSelected() || c6.isSelected();

                if (!anySelected) {
                    JOptionPane.showMessageDialog(null, "Select at least one Service");
                    return;
                }

                if (c7.isSelected() == false) {
                    JOptionPane.showMessageDialog(null, "Declaration box is not checked");
                    return;
                }

                if (c8.isSelected() == false) {
                    JOptionPane.showMessageDialog(null, "Please Agree to the T&C");
                }
                else {

                    Connect c = new Connect();

                    String query = "insert into SignUpThree values('"+ formno +"', '"+ acc_type +"', '"+ Cardnumber +"', '"+ Pinnumber +"', '"+ facilities +"')";
                    String query1 = "insert into login values('"+ formno +"', '"+ Cardnumber +"', '"+ Pinnumber +"')";

                    c.s.executeUpdate(query);
                    c.s.executeUpdate(query1);

                    JOptionPane.showMessageDialog(null, "Card Number :" + Cardnumber + "\n Pin : " + Pinnumber);
                }
            } catch (Exception e) {
                System.out.println(e);
            }


        } else if (ae.getSource() == cancel) {

            acc_type.clearSelection();

            c1.setSelected(false);
            c2.setSelected(false);
            c3.setSelected(false);
            c4.setSelected(false);
            c5.setSelected(false);
            c6.setSelected(false);
            c7.setSelected(false);
            c8.setSelected(false);

        }

    }

        public static void main(String[] args) {

        new SignUpThree("");
    }


}
