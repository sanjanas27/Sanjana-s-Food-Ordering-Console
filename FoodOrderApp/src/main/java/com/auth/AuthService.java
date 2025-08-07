package com.auth;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

import com.util.DBUtil;

public class AuthService {
	
	static Scanner sc = new Scanner(System.in);

    public static boolean adminLogin() {
        System.out.print("Enter Admin Username: ");
        String uname = sc.nextLine().trim();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine().trim();

        if (uname.isEmpty() || pass.isEmpty()) {
            System.out.println("Username and password cannot be empty.");
            return false;
        }

        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM admin WHERE username=? AND password=?");
            ps.setString(1, uname);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            return rs.next(); 
        } catch (SQLException e) {
            System.out.println("Database error during admin login: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
        return false;
    }

    public static boolean userLogin() {
        System.out.print("Enter Username: ");
        String uname = sc.nextLine().trim();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine().trim();

        if (uname.isEmpty() || pass.isEmpty()) {
            System.out.println("Username and password cannot be empty.");
            return false;
        }

        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, uname);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            return rs.next(); 
        } catch (SQLException e) {
            System.out.println("Database error during user login: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
        return false;
    }

    public static void registerUser() {
        System.out.print("Enter New Username: ");
        String uname = sc.nextLine().trim();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine().trim();

        if (uname.isEmpty() || pass.isEmpty()) {
            System.out.println("Username and password cannot be empty.");
            return;
        }

        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO users(username, password) VALUES (?, ?)");
            ps.setString(1, uname);
            ps.setString(2, pass);
            int rowsInserted = ps.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("User registered successfully!");
            } else {
                System.out.println("Registration failed. Try again.");
            }

        } catch (SQLIntegrityConstraintViolationException dupEx) {
            System.out.println("Username already exists. Please choose a different username.");
        } catch (SQLException sqlEx) {
            System.out.println("SQL Error: " + sqlEx.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error during registration: " + e.getMessage());
        }
    }

}
