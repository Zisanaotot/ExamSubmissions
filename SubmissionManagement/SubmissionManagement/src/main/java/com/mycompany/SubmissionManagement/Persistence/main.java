/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.Persistence;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author student
 */
public class main {
    
    private static Connection getCon() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/SUBMISSIONBANK?autoReconnect=true&useSSL=false", "root", "student");
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            System.out.println(e);
        }
        return conn;
    }
    
    public static void main(String[] args) {
        
        try {
            Connection con = getCon();
            if (con != null) {
                System.out.println("Connection Successful");
            } else {
                System.out.println("Connection Failed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
