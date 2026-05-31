package src;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            Class.forName("oracle.jdbc.OracleDriver");

            Connection con =
                    DriverManager.getConnection(
                            "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                            "mgps",
                            "mgps123");

            System.out.println("Connected Successfully");

            return con;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {

        getConnection();

    }
}