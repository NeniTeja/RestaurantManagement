package com.project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConnectionManager {
    public static Connection getConnection() {
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "JDBC:mysql://localhost:3306/jsf";
        String username = "root";
        String password = "Harsha#123#";
        Connection connection = null;
        try {
            Class.forName(driver);
            connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

}