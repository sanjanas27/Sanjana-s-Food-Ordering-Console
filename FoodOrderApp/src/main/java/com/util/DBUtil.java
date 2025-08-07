package com.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

	 public static Connection getConnection() throws Exception {
	        String url = "jdbc:mysql://localhost:3306/food_ordering_main";
	        String user = "root"; 
	        String pass = "anjali"; 
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        return DriverManager.getConnection(url, user, pass);
	    }
}
