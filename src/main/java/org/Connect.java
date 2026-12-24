package org;

import java.sql.*;

public class Connect {

    Connection c;
    Statement s;

    private static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set the " + name + " environment variable.");
        }
        return value;
    }

    public Connect() {

        try  {
            c = DriverManager.getConnection(
                    requiredEnv("ATM_DB_URL"),
                    requiredEnv("ATM_DB_USER"),
                    requiredEnv("ATM_DB_PASSWORD"));
            s = c.createStatement();

        }
        catch (Exception e) {

            System.out.println(e);
        }

    }
}
