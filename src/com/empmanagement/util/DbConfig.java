package com.empmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {

    private static final String dbURL = "jdbc:mysql://localhost:3306/employees_informations";
    private static final String userName = "root";
    private static final String password = "root";
    private static Connection connection = null;

    public Connection getDbConnection(){
        try {
            connection = DriverManager.getConnection(dbURL,userName,password);
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Enable to connect database");
        }
        return connection;
    }


}
