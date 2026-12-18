
package com.smartbank.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String DRIVER = "oracle.jdbc.OracleDriver";
    private static final String DBURL = "jdbc:oracle:thin:@localhost:1521/freepdb1";
    private static final String UNAME = "sujit";
    private static final String PWD = "Sujit123";

    public static Connection getConn() {

        Connection con = null;

        try {
            Class.forName(DRIVER);

            con = DriverManager.getConnection(DBURL, UNAME, PWD);

            System.out.println("Database connected successfully!");

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
