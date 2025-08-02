package org;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class MiniStatement extends JFrame {

    String pinnum;

    MiniStatement (String pinnum) {

        this.pinnum = pinnum;

        setTitle("Mini Statement");
        setLayout(null);

        JLabel mini = new JLabel();
        mini.setBounds(20, 140,400,200);
        add(mini);

        JLabel bankname = new JLabel("Asad's Bank");
        bankname.setBounds(120,20,150,25);
        bankname.setFont(new Font("Raleway", Font.BOLD, 20));
        add(bankname);

        JLabel cnum = new JLabel();
        cnum.setBounds(20,80,300,20);
        add(cnum);

        JLabel bal = new JLabel();
        bal.setBounds(20,400,300,20);
        add(bal);

        try {

            Connect c = new Connect();
            ResultSet rs = c.s.executeQuery("select * from login where pin = '"+pinnum+"'");

            while (rs.next()) {

                cnum.setText("Card Number : " + rs.getString("Card_Num").substring(0,4) + "XXXXXXXX" + rs.getString("Card_Num").substring(12));
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        try {

            Connect c = new Connect();
            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnum+"' ORDER BY date1 DESC LIMIT 5");
            StringBuilder statementHtml = new StringBuilder("<html>");

            while (rs.next()) {

                String date = rs.getString("date1");
                String amount = rs.getString("amount");
                String type = rs.getString("type_of_transac");

                statementHtml.append(date)
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(amount)
                        .append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(type)
                        .append("<br><br>");

            }
            statementHtml.append("</html>");
            mini.setText(statementHtml.toString());

        } catch (Exception e) {

            System.out.println(e);
        }

        int balance = 0;
        try {
            Connect c = new Connect();
            ResultSet rs1 = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnum + "'");

            while (rs1.next()) {
                String type = rs1.getString("type_of_transac");
                int transAmount = Integer.parseInt(rs1.getString("amount"));

                if (type.equalsIgnoreCase("Deposit")) {
                    balance += transAmount;
                } else {
                    balance -= transAmount;
                }
            }
            bal.setText("Your Current Balance is : Rs. " + balance);
        } catch (Exception e) {
            System.out.println("Balance error: " + e);
        }


        setSize(400,600);
        setLocation(20,20);
        getContentPane().setBackground(Color.WHITE);


        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
}
