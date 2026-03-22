package Sessoin11.Bai2.context2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext2 {

    private static final String URL = "jdbc:mysql://localhost:3306/Medixin_db";
    private static final String USER = "root";
    private static final String PASSWORD = "30063008";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}