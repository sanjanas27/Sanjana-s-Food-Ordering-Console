package com.food;

import java.util.Scanner;

import com.auth.AuthService;
import com.foodorder.admin.AdminPanel;
import com.foodorder.customer.CustomerPanel;

public class MainApp {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\n------ TOMATO Food Ordering System -------");
                System.out.println("1. Admin Login");
                System.out.println("2. Existing User Login");
                System.out.println("3. New User Registration");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                String input = sc.nextLine();
                int ch = validateIntegerInput(input, 1, 4);

                switch (ch) {
                    case 1:
                        if (AuthService.adminLogin()) {
                            System.out.println("Admin login successful.");
                            AdminPanel.showAdminPanel();
                        } else {
                            System.out.println("Invalid admin credentials.");
                        }
                        break;
                    case 2:
                        if (AuthService.userLogin()) {
                            System.out.println("Login successful.");
                            CustomerPanel.showCustomerPanel();
                        } else {
                            System.out.println("Invalid user credentials.");
                        }
                        break;
                    case 3:
                        AuthService.registerUser();
                        break;
                    case 4:
                        System.out.println("Thank you! Exiting...");
                        return;
                }

            } catch (IllegalArgumentException e) {
                System.out.println(" " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private static int validateIntegerInput(String input, int min, int max) {
        try {
            double doubleVal = Double.parseDouble(input);

            
            if (doubleVal % 1 != 0) {
                throw new IllegalArgumentException("Please enter whole rupees only (no paise).");
            }

            int intVal = (int) doubleVal;

            
            if (intVal < min || intVal > max) {
                throw new IllegalArgumentException("Invalid option. Choose between " + min + " and " + max + ".");
            }

            return intVal;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid input. Please enter numbers only.");
        }
    }

}
