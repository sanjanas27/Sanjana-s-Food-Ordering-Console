package com.foodorder.delivery;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DeliveryService {
	
	public static String choosePartner() {
        Scanner sc = new Scanner(System.in);
        String partner = "Swiggy";  

        try {
            boolean valid = false;
            while (!valid) {
                System.out.println("\nChoose a Delivery Partner:");
                System.out.println("1. Swiggy");
                System.out.println("2. Zomato");
                System.out.print("Enter choice: ");

                try {
                    int choice = sc.nextInt();
                    switch (choice) {
                        case 1:
                            partner = "Swiggy";
                            valid = true;
                            break;
                        case 2:
                            partner = "Zomato";
                            valid = true;
                            break;
                        default:
                            System.out.println("Invalid choice. Please enter 1 or 2.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number (1 or 2).");
                    sc.nextLine();
                }
            }
        } catch (Exception e) {
            System.out.println("Unexpected error occurred: " + e.getMessage());
        }

        return partner;
    }

}
