package com.quiz.dao;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
public static Connection getConnection(){
Connection con =null;
        try {
            String url = "jdbc:mysql://localhost:3306/employee_db";
            String username = "root";
            String password = "Naga@123";

            con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            e.printStackTrace();

        }

        return con;
    }
}
