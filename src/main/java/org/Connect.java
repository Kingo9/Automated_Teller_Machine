package org;

import java.sql.*;

public class Connect {

    Connection c;
    Statement s;

    public Connect() {

        try  {
            c = DriverManager.getConnection("jdbc:mysql:///BankManagementSystem", "root", "1122asad");
            s = c.createStatement();

        }
        catch (Exception e) {

            System.out.println(e);
        }

    }
}
