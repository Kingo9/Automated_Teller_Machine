package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class SignUpTwo extends JFrame implements ActionListener{


    JComboBox religioncb, categorycb, incomecb, educationalcb, occupationcb;
    JTextField pnumbertf, anumbertf;
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    String formno;



    SignUpTwo(String formno) {

        this.formno = formno;
        setSize(800, 800);
        setLocation(350, 40);
        setLayout(null);
        setTitle("Application Form Page 2");

        getContentPane().setBackground(Color.white);

        JLabel adetails = new JLabel("Page 2 : Additional Details");
        adetails.setFont(new Font("Raleway", Font.BOLD, 28));
        adetails.setBounds(220, 50, 400, 40);
        add(adetails);

        JLabel religion = new JLabel("Religion :");
        religion.setFont(new Font("Raleway", Font.BOLD, 20));
        religion.setBounds(80, 140, 100, 25);
        add(religion);

        String [] sreligion = {"Muslim", "Hindu", "Sikh", "Christian", "Other"};
        religioncb = new JComboBox<>(sreligion);
        religioncb.setFont(new Font("Arial", Font.BOLD, 14));
        religioncb.setBounds(300, 140, 400, 25);
        religioncb.setBackground(Color.white);
        add(religioncb);


        JLabel category = new JLabel("Category :");
        category.setFont(new Font("Raleway", Font.BOLD, 20));
        category.setBounds(80, 185, 150, 25);
        add(category);

        String [] scategory = {"Open", "OBC", "ST", "SC", "Others"};
        categorycb = new JComboBox(scategory);
        categorycb.setFont(new Font("Arial", Font.BOLD, 14));
        categorycb.setBounds(300, 185, 400, 25);
        categorycb.setBackground(Color.white);
        add(categorycb);


        JLabel income = new JLabel("Income :");
        income.setFont(new Font("Raleway", Font.BOLD, 20));
        income.setBounds(80, 230, 150, 25);
        add(income);

        String [] sincome = {"< 1 Lakh", "< 2.5 Lakh", "< 5 Lakh", "< 10 Lakh", "More than 10 Lakh"};
        incomecb = new JComboBox(sincome);
        incomecb.setFont(new Font("Raleway", Font.BOLD, 14));
        incomecb.setBounds(300,230,400,25);
        incomecb.setBackground(Color.white);
        add(incomecb);


        JLabel Education = new JLabel("Educational");
        Education.setFont(new Font("Raleway", Font.BOLD, 20));
        Education.setBounds(80, 275, 150, 25);
        add(Education);

        JLabel qualification = new JLabel("Qualification :");
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        qualification.setBounds(80, 300, 150, 25);
        add(qualification);

        String [] seducation = {"Non - Graduate", "Graduate", "Under - Graduate", "Doctarate", "Others"};
        educationalcb = new JComboBox(seducation);
        educationalcb.setFont(new Font("Raleway", Font.BOLD, 14));
        educationalcb.setBackground(Color.WHITE);
        educationalcb.setBounds(300,290,400,25);
        add(educationalcb);

        JLabel Occupation = new JLabel("Occupation :");
        Occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        Occupation.setBounds(80, 345, 150, 25);
        add(Occupation);

        String [] soccupation = {"Salaried", "Self - Employed", "Business", "Housewife", "Others"};
        occupationcb = new JComboBox(soccupation);
        occupationcb.setFont(new Font("Arial", Font.BOLD, 14));
        occupationcb.setBounds(300, 345, 400, 25);
        occupationcb.setBackground(Color.WHITE);
        add(occupationcb);


        JLabel pan_number = new JLabel("Pan Number :");
        pan_number.setFont(new Font("Raleway", Font.BOLD, 20));
        pan_number.setBounds(80, 390, 180, 25);
        add(pan_number);

        pnumbertf = new JTextField();
        pnumbertf.setFont(new Font("Arial", Font.BOLD, 14));
        pnumbertf.setBounds(300, 390, 400, 25);
        add(pnumbertf);


        JLabel adhaar_number = new JLabel("Adhaar Number :");
        adhaar_number.setFont(new Font("Raleway", Font.BOLD, 20));
        adhaar_number.setBounds(80, 435, 180, 25);
        add(adhaar_number);

        anumbertf = new JTextField();
        anumbertf.setFont(new Font("Arial", Font.BOLD, 14));
        anumbertf.setBounds(300, 435, 400, 25);
        add(anumbertf);


        JLabel Scitizen = new JLabel("Senoir Citizen :");
        Scitizen.setFont(new Font("Raleway", Font.BOLD, 20));
        Scitizen.setBounds(80, 480, 180, 25);
        add(Scitizen);

        syes = new JRadioButton("Yes");
        syes.setFont(new Font("Arial", Font.BOLD, 14));
        syes.setBounds(300, 482 , 80, 25);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setFont(new Font("Arial", Font.BOLD, 14));
        sno.setBackground(Color.WHITE);
        sno.setBounds(400, 482, 50, 25);
        add(sno);

        ButtonGroup s_citizen = new ButtonGroup();
        s_citizen.add(syes);
        s_citizen.add(sno);


        JLabel Exist_acc = new JLabel("Existing Account :");
        Exist_acc.setFont(new Font("Raleway", Font.BOLD, 20));
        Exist_acc.setBounds(80, 525, 180, 25);
        add(Exist_acc);

        eyes = new JRadioButton("Yes");
        eyes.setFont(new Font("Arial", Font.BOLD, 14));
        eyes.setBounds(300, 527, 80, 25);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setFont(new Font("Arial", Font.BOLD, 14));
        eno.setBounds(400, 527, 50, 25);
        eno.setBackground(Color.WHITE);
        add(eno);

        ButtonGroup e_account = new ButtonGroup();
        e_account.add(eyes);
        e_account.add(eno);

        next = new JButton("Next");
        next.setBounds(580, 620, 100, 30);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 18));
        next.addActionListener(this);
        add(next);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String religion = (String) religioncb.getSelectedItem();
        String category = (String) categorycb.getSelectedItem();
        String income = (String) incomecb.getSelectedItem();
        String qualification = (String) educationalcb.getSelectedItem();
        String occupation = (String) occupationcb.getSelectedItem();
        String pan_number = pnumbertf.getText();
        String adhaar_number = anumbertf.getText();
        String senior_citizen = null;

        if (syes.isSelected()) {

            senior_citizen = "Yes";
        } else if (sno.isSelected()) {

            senior_citizen = "No";
        }

        String existing_acc = null;

        if (eyes.isSelected()) {

            existing_acc = "Yes";
        } else if (eno.isSelected()) {

            existing_acc = "No";
        }


        try {

                Connect c = new Connect();
                String query = "insert into SignUpTwo values('" + formno + "','" + religion + "','" + category + "','" + income + "','" + qualification + "','" + occupation + "','" + pan_number + "','" + adhaar_number + "','" + senior_citizen + "','" + existing_acc + "')";
                c.s.executeUpdate(query);

            setVisible(false);
            new SignUpThree(formno).setVisible(true);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main (String[]args){

        new SignUpTwo("");
    }

}
