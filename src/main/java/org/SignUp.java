package org;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

public class SignUp extends JFrame implements ActionListener {


    long random;
    JTextField nametf, fnametf, emailtf, addresstf, citytf, statetf, pincodetf;
    JButton next;
    JRadioButton male, female, married, Unmarried, Others;
    DatePicker d1;


    SignUp() {

        Random rm = new Random();
        random = Math.abs((rm.nextLong() % 9000L) + 1000L);

        setSize(800, 800);
        setLocation(350, 40);
        setLayout(null);
        setTitle("Application Form");

        getContentPane().setBackground(Color.white);

        JLabel Fno = new JLabel("Application No. " + random);
        Fno.setFont(new Font("Raleway", Font.BOLD, 38));
        Fno.setBounds(200, 20, 600, 40);
        add(Fno);

        JLabel pdetails = new JLabel("Page 1 : Personal Details");
        pdetails.setFont(new Font("Raleway", Font.BOLD, 22));
        pdetails.setBounds(260, 80, 400, 25);
        add(pdetails);

        JLabel name = new JLabel("Name :");
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100, 140, 100, 25);
        add(name);

        nametf = new JTextField();
        nametf.setFont(new Font("Arial", Font.BOLD, 14));
        nametf.setBounds(300, 140, 400, 25);
        add(nametf);


        JLabel fname = new JLabel("Father's Name :");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 185, 150, 25);
        add(fname);

        fnametf = new JTextField();
        fnametf.setFont(new Font("Arial", Font.BOLD, 14));
        fnametf.setBounds(300, 185, 400, 25);
        add(fnametf);


        JLabel dob = new JLabel("Date of Birth :");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 230, 150, 25);
        add(dob);

        DatePickerSettings settings = new DatePickerSettings();
        settings.setAllowKeyboardEditing(true);
        d1 = new DatePicker(settings);
        d1.setForeground(Color.red);
        d1.setBounds(300, 230, 300, 25);
        add(d1);


        JLabel gender = new JLabel("Gender :");
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100, 275, 150, 25);
        add(gender);

        male = new JRadioButton("Male");
        male.setBounds(300, 275, 100, 25);
        male.setBackground(Color.WHITE);
        add(male);


        female = new JRadioButton("Female");
        female.setBounds(400, 275, 100, 25);
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup gendergrp = new ButtonGroup();
        gendergrp.add(male);
        gendergrp.add(female);


        JLabel email = new JLabel("Email Address :");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 320, 150, 25);
        add(email);

        emailtf = new JTextField();
        emailtf.setFont(new Font("Arial", Font.BOLD, 14));
        emailtf.setBounds(300, 320, 400, 25);
        add(emailtf);

        JLabel marry = new JLabel("Marital Status :");
        marry.setFont(new Font("Raleway", Font.BOLD, 20));
        marry.setBounds(100, 365, 150, 25);
        add(marry);

        married = new JRadioButton("Married");
        married.setBounds(300, 365, 100, 25);
        married.setBackground(Color.WHITE);
        add(married);


        Unmarried = new JRadioButton("Unmarried");
        Unmarried.setBounds(400, 365, 100, 25);
        Unmarried.setBackground(Color.WHITE);
        add(Unmarried);

        Others = new JRadioButton("Others");
        Others.setBounds(500, 365, 100, 25);
        Others.setBackground(Color.WHITE);
        add(Others);

        ButtonGroup marrygrp = new ButtonGroup();
        marrygrp.add(Unmarried);
        marrygrp.add(married);
        marrygrp.add(Others);


        JLabel address = new JLabel("Address :");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 410, 150, 25);
        add(address);

        addresstf = new JTextField();
        addresstf.setFont(new Font("Arial", Font.BOLD, 14));
        addresstf.setBounds(300, 410, 400, 25);
        add(addresstf);


        JLabel state = new JLabel("State :");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100, 500, 150, 25);
        add(state);

        statetf = new JTextField();
        statetf.setFont(new Font("Arial", Font.BOLD, 14));
        statetf.setBounds(300, 500, 250, 25);
        add(statetf);


        JLabel city = new JLabel("City :");
        city.setFont(new Font("Raleway", Font.BOLD, 20));
        city.setBounds(100, 455, 150, 25);
        add(city);

        citytf = new JTextField();
        citytf.setFont(new Font("Arial", Font.BOLD, 14));
        citytf.setBounds(300, 455, 250, 25);
        add(citytf);


        JLabel Pincode = new JLabel("Pincode :");
        Pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        Pincode.setBounds(100, 545, 150, 25);
        add(Pincode);

        pincodetf = new JTextField();
        pincodetf.setFont(new Font("Arial", Font.BOLD, 14));
        pincodetf.setBounds(300, 545, 200, 25);
        add(pincodetf);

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

        if (ae.getSource() == next) {

        String formno = "" + random;
        String name = nametf.getText();
        String fname = fnametf.getText();
        String dob = d1.getDate().toString();
        String gender = null;
        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        }

        String marital = null;
        if (married.isSelected()) {
            marital = "Married";
        } else if (Unmarried.isSelected()) {
            marital = "Unmarried";
        } else if (Others.isSelected()) {
            marital = "Situationship";
        }

        String email = emailtf.getText();
        String address = addresstf.getText();
        String city = citytf.getText();
        String state = statetf.getText();
        String pincode = pincodetf.getText();

        try {

            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Name is required");

            } else {
                Connect c = new Connect();
                String query = "insert into SignUp values('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + marital + "','" + email + "','" + address + "','" + city + "','" + state + "','" + pincode + "')";
                c.s.executeUpdate(query);

                setVisible(false);
                new SignUpTwo(formno).setVisible(true);
            }
        } catch (Exception e) {

            System.out.println(e);
        }


        }

    }

        public static void main (String[]args){

            new SignUp();
        }

    }
