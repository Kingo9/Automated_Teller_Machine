package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PinChange extends JFrame implements ActionListener {

    JTextField pin, repin;
    JButton change, back;
    String pinnum;

    PinChange(String pinnum) {

        this.pinnum = pinnum;

        setLayout(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setBounds(245, 300, 300, 30);
        text.setFont(new Font("System", Font.BOLD, 18));
        text.setForeground(Color.WHITE);
        image.add(text);

        JLabel pintext = new JLabel("Enter new PIN :");
        pintext.setBounds(165, 360, 150, 20);
        pintext.setFont(new Font("System", Font.BOLD, 16));
        pintext.setForeground(Color.WHITE);
        image.add(pintext);

        JLabel repintext = new JLabel("Re-Enter new PIN :");
        repintext.setBounds(165, 400, 150, 20);
        repintext.setFont(new Font("System", Font.BOLD, 16));
        repintext.setForeground(Color.WHITE);
        image.add(repintext);

        pin = new JTextField();
        pin.setBounds(300,362,150,20);
        pin.setFont(new Font("Raleway",Font.BOLD, 16));
        pin.addActionListener(this);
        image.add(pin);

        repin = new JTextField();
        repin.setBounds(320,402,150,20);
        repin.setFont(new Font("Raleway",Font.BOLD, 16));
        repin.addActionListener(this);
        image.add(repin);

        change = new JButton("Change PIN");
        change.setBounds(365, 485, 140, 30);
        change.addActionListener(this);
        image.add(change);

        back = new JButton("Back");
        back.setBounds(365,520,140,30);
        back.addActionListener(this);
        image.add(back);

        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent ae) {


        if (ae.getSource() == back) {

            setVisible(false);
            new Transactions(pinnum).setVisible(true);
        }
        else {

            String pin1 = pin.getText().trim();
            String pin2 = repin.getText().trim();

            try {

                if (pin1.isEmpty()) {

                    JOptionPane.showMessageDialog(null, "Please Enter new PIN");
                }

                if (pin2.isEmpty()) {

                    JOptionPane.showMessageDialog(null, "Please re-enter the new PIN");
                }

            } catch (NumberFormatException ne) {

                JOptionPane.showMessageDialog(null, "Please enter a numeric pin");
            }

            if (pin1.equals(pin2)) {

                try {

                    Connect c = new Connect();
                    String query = "update bank set Pin = '"+pin2+"' where Pin = '"+pinnum+"'";
                    String query1 = "update login set Pin = '"+pin2+"' where Pin = '"+pinnum+"'";
                    String query2 = "update SignUpThree set PinNumber = '"+pin2+"' where PinNumber = '"+pinnum+"'";

                    c.s.executeUpdate(query);
                    c.s.executeUpdate(query1);
                    c.s.executeUpdate(query2);

                    JOptionPane.showMessageDialog(null, "PIN changed successfully");

                    setVisible(false);
                    new Transactions(pin2).setVisible(true);

                } catch (Exception e) {
                    System.out.println(e);
                }
            }
            else {

                JOptionPane.showMessageDialog(null, "Entered PINs doesn't match");
            }
        }
    }

    public static void main(String[] args) {

        new PinChange("");
    }
}
