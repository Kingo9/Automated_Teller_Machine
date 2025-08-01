package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JLabel avail_balance, fetch_balance;
    JButton check, back, print;
    String pinnum;
    int currentbalance = -1;

    BalanceEnquiry(String pinnum) {

        this.pinnum = pinnum;

        setLayout(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

        avail_balance = new JLabel("Check your Available Balance");
        avail_balance.setBounds(205,300,300,20);
        avail_balance.setFont(new Font("System", Font.BOLD, 18));
        avail_balance.setForeground(Color.WHITE);
        image.add(avail_balance);


        fetch_balance = new JLabel(" ");
        fetch_balance.setBounds(190, 380, 300, 20);
        fetch_balance.setForeground(Color.WHITE);
        fetch_balance.setFont(new Font("SYSTEM", Font.BOLD, 16));
        image.add(fetch_balance);

        check = new JButton("Check Balance");
        check.setBounds(165,485, 140, 30);
        check.addActionListener(this);
        image.add(check);

        print = new JButton("Print");
        print.setBounds(365, 485, 140, 30);
        print.addActionListener(this);
        image.add(print);

        back = new JButton("Back");
        back.setBounds(365,520,140,30);
        back.addActionListener(this);
        image.add(back);



        setSize(900,900);
        setLocation(300,0);
//        setUndecorated(true);

        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == check) {

            fetch_balance.setText("Fetching Balance ....");
            fetch_balance.setBounds(265,380, 300, 20);

            check.setEnabled(false);

            SwingWorker<Integer, Void> worker = new SwingWorker<Integer, Void>() {
                @Override
                protected Integer doInBackground() throws Exception {

                    Thread.sleep(2500);

                    int totaldeposits = 0;
                    int totalwithdrawals = 0;

                    try {

                        Connect c = new Connect();

                        String depositquery = "SELECT SUM(amount + 0) FROM bank WHERE pin = '"+pinnum+"' AND type_of_transac = 'deposit' ";
                        ResultSet rs1 = c.s.executeQuery(depositquery);
                        if (rs1.next()) {

                            totaldeposits = rs1.getInt(1);
                        }

                        String withdrawquery = "SELECT SUM(amount + 0) FROM bank WHERE pin = '"+pinnum+"' AND type_of_transac = 'Withdraw' ";
                        ResultSet rs2 = c.s.executeQuery(withdrawquery);
                        if (rs2.next()) {

                            totalwithdrawals = rs2.getInt(1);
                        }
                    }

                    catch (Exception e) {
                        System.out.println(e);
                    }

                    return totaldeposits - totalwithdrawals;
                }

                @Override
                protected void done() {
                    try {

                        int balance = get();
                        currentbalance = get();
                        fetch_balance.setBounds(190,380,300,20);
                        fetch_balance.setText("Your Available Balance is : Rs. " + balance);
                        fetch_balance.setFont(new Font("Raleway", Font.BOLD, 16));
                    }
                    catch (Exception e) {
                        System.out.println(e);
                    }
                    finally {
                        check.setEnabled(true);
                    }

                }
            };

            worker.execute();
        }

        if (ae.getSource() == back) {

            setVisible(false);
            new Transactions(pinnum).setVisible(true);
        }

        if (ae.getSource() == print) {

            if (currentbalance == -1) {

                JOptionPane.showMessageDialog(null,"Please Fetch your Balance first");
            }
            else {

                JOptionPane.showMessageDialog(null,"Available Balance is : Rs. " + currentbalance);
            }
        }
    }

    public static void main(String[] args) {

        new BalanceEnquiry("");
    }
}


