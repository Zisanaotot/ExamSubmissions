package com.mycompany.SubmissionManagement.Persistence;

import com.mycompany.SubmissionManagement.Helper.Content;
import com.mycompany.SubmissionManagement.Helper.FileData;
import com.mycompany.SubmissionManagement.*;
import java.sql.*;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Admin_CRUD {
    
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

    // Validate admin credentials
    public static boolean validateAdmin(String username, String password) {
        if (!username.equals("admin")){
            return false;
        }
        else {
            try {
                Connection con = getCon();
                
                String query = "select * from Admin WHERE username LIKE 'admin'";

                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String pass = rs.getString("password");
                    String user = rs.getString("username");
                    if (username.equals("admin") && pass.equals(password)){
                        return true;
                    }
                    else {
                        return false;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }


    // Fetch exams/study halls that are approved (ApprovalStatus = 1)
    public static ArrayList<Content> getAddedContent() {
        ArrayList<Content> contentList = new ArrayList<>();
        String query = "SELECT s.id, s.CourseName, s.CourseInstructor, s.term, f.Name, f.FileData, DATE(u.UploadDate) AS UploadDate " +
                       "FROM File f " +
                       "JOIN Submission s ON f.submission_id = s.id " +
                       "JOIN User_SUBMISSION_Upload u ON u.submissionid = s.id " +
                       "WHERE s.ApprovalStatus = '1'";



        try (Connection con = getCon();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();) {

            while (rs.next()) {
                Content content = new Content(
                    rs.getInt("id"),
                    rs.getString("CourseName"),
                    rs.getString("CourseInstructor"),
                    rs.getString("term"),
                    rs.getString("Name"),
                    rs.getBytes("FileData"),
                    rs.getTimestamp("UploadDate")
                );
                contentList.add(content);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contentList;
    }
    
    // Fetch ALL content
    public static ArrayList<Content> getAllContent() {
        ArrayList<Content> contentList = new ArrayList<>();
        String query = "SELECT s.id, s.CourseName, s.CourseInstructor, s.term, f.Name, f.FileData, DATE(u.UploadDate) AS UploadDate " +
                       "FROM File f " +
                       "JOIN Submission s ON f.submission_id = s.id " +
                       "JOIN User_SUBMISSION_Upload u ON u.submissionid = s.id ";



        try (Connection con = getCon();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();) {

            while (rs.next()) {
                Content content = new Content(
                    rs.getInt("id"),
                    rs.getString("CourseName"),
                    rs.getString("CourseInstructor"),
                    rs.getString("term"),
                    rs.getString("Name"),
                    rs.getBytes("FileData"),
                    rs.getTimestamp("UploadDate")
                );
                contentList.add(content);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contentList;
    }

    // Fetch PENDING submissions (ApprovalStatus = 0)
    public static ArrayList<Content> getSubmittedContent() {
        ArrayList<Content> contentList = new ArrayList<>();
        String query = "SELECT s.id, s.CourseName, s.CourseInstructor, s.term, f.Name, f.FileData, DATE(u.UploadDate) AS UploadDate " +
                       "FROM File f " +
                       "JOIN Submission s ON f.submission_id = s.id " +
                       "JOIN User_SUBMISSION_Upload u ON u.submissionid = s.id " +
                       "WHERE s.ApprovalStatus = '0'";


        try (Connection con = getCon();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();) {

            while (rs.next()) {
                Content content = new Content(
                    rs.getInt("id"),
                    rs.getString("CourseName"),
                    rs.getString("CourseInstructor"),
                    rs.getString("term"),
                    rs.getString("Name"),
                    rs.getBytes("FileData"),
                    rs.getTimestamp("UploadDate")
                );
                contentList.add(content);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contentList;
    }
    
    public static void approveSubmission(int submissionId) {
        String query = "UPDATE Submission SET ApprovalStatus = '1' WHERE id = ?";
        try (Connection con = getCon(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, submissionId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteSubmission(int submissionId) {
        String query = "DELETE FROM Submission WHERE id = ?";
        try (Connection con = getCon(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, submissionId);
            ps.executeUpdate();
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteApprovedSubmission(int submissionId) {
        String sql1 = "DELETE FROM File WHERE submission_id = ?";
        String sql2 = "DELETE FROM User_SUBMISSION_Upload WHERE submissionid = ?";
        String sql3 = "DELETE FROM Submission WHERE id = ?";

        try (Connection con = getCon()) {
            con.setAutoCommit(false);

            try (PreparedStatement pstmt1 = con.prepareStatement(sql1);
                 PreparedStatement pstmt2 = con.prepareStatement(sql2);
                 PreparedStatement pstmt3 = con.prepareStatement(sql3)) {

                pstmt1.setInt(1, submissionId);
                pstmt1.executeUpdate();

                pstmt2.setInt(1, submissionId);
                pstmt2.executeUpdate();

                pstmt3.setInt(1, submissionId);
                pstmt3.executeUpdate();

                con.commit();
            } catch (SQLException e) {
                con.rollback();
                e.printStackTrace();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // This method retrieves the file data for a given submission ID
    public static FileData getFileDataBySubmissionId(int submissionId) {
        FileData fileData = null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = getCon();
            String sql = "SELECT Name, FileData FROM File WHERE submission_id = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, submissionId);
            rs = stmt.executeQuery();

            if (rs.next()) {
                String fileName = rs.getString("Name");
                byte[] fileContent = rs.getBytes("FileData");
                fileData = new FileData(fileName, fileContent);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return fileData;
    }
    
}