package com.foodorder.customer;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.foodorder.admin.MenuManager;
import com.foodorder.delivery.DeliveryService;
import com.foodorder.model.FoodItem;
import com.foodorder.model.Invoice;

public class CustomerPanel {

	 public static void showCustomerPanel() {
	        Scanner sc = new Scanner(System.in);
	        Order order = new Order();
	        List<FoodItem> menu;

	        
	        try {
	            menu = MenuManager.getMenu();
	            if (menu == null || menu.isEmpty()) {
	                throw new NullPointerException("Menu is empty or not loaded.");
	            }
	        } catch (NullPointerException e) {
	            System.out.println("Menu not available: " + e.getMessage());
	            return;
	        } catch (Exception e) {
	            System.out.println("Unexpected error while loading menu: " + e.getMessage());
	            return;
	        }

	        
	        while (true) {
	            try {
	                System.out.println("\n--- Customer Menu ---");
	                MenuManager.showMenu();
	                System.out.println("0. Finish Order");
	                System.out.print("Choose item number: ");
	                int choice = sc.nextInt();

	                if (choice == 0) break;
	                if (choice < 1 || choice > menu.size()) {
	                    throw new IndexOutOfBoundsException("Invalid menu selection.");
	                }

	                int qty;
	                while (true) {
	                    try {
	                        System.out.print("Enter quantity (max 50): ");
	                        qty = sc.nextInt();

	                        if (qty <= 0) {
	                            System.out.println("Quantity must be at least 1.");
	                        } else if (qty > 50) {
	                            System.out.println("Maximum quantity allowed per item is 50.");
	                        } else {
	                            break;
	                        }
	                    } catch (InputMismatchException e) {
	                        System.out.println("Invalid input. Please enter a valid number.");
	                        sc.nextLine(); 
	                    }
	                }

	                FoodItem item = menu.get(choice - 1);
	                if (item == null) {
	                    throw new NullPointerException("Selected item not found.");
	                }

	                order.addItem(item, qty);
	                System.out.println("Item added: " + item.getName() + " x" + qty);

	            } catch (InputMismatchException e) {
	                System.out.println("Invalid input. Enter numbers only.");
	                sc.nextLine(); 
	            } catch (IndexOutOfBoundsException | NullPointerException | IllegalArgumentException e) {
	                System.out.println(" " + e.getMessage());
	            } catch (Exception e) {
	                System.out.println("An unexpected error occurred: " + e.getMessage());
	                break;
	            }
	        }

	        
	        if (order.getItems().isEmpty()) {
	            System.out.println("❗ Order is empty. Nothing to process.");
	            return;
	        }

	        
	        double total;
	        try {
	            total = order.getTotal();
	        } catch (ArithmeticException e) {
	            System.out.println("Error calculating total: " + e.getMessage());
	            return;
	        }

	        double discount = total > 500 ? 50 : 0;
	        double finalAmount = total - discount;

	       
	        String paymentMode = "Cash";
	        while (true) {
	            try {
	                System.out.println("\nChoose Payment Method:");
	                System.out.println("1. Cash");
	                System.out.println("2. UPI");
	                System.out.print("Enter choice: ");
	                int pay = sc.nextInt();

	                if (pay == 1 || pay == 2) {
	                    paymentMode = (pay == 2) ? "UPI" : "Cash";
	                    break;
	                } else {
	                    System.out.println("Invalid option. Choose 1 or 2.");
	                }

	            } catch (InputMismatchException e) {
	                System.out.println("Numbers only,please enter 1 or 2.");
	                sc.nextLine(); 
	            } catch (Exception e) {
	                System.out.println("Error selecting payment method: " + e.getMessage());
	                return;
	            }
	        }

	        
	        String deliveryPartner;
	        try {
	            deliveryPartner = DeliveryService.choosePartner();
	        } catch (Exception e) {
	            System.out.println("Error choosing delivery partner. Defaulting to Swiggy.");
	            deliveryPartner = "Swiggy";
	        }

	       
	        try {
	            Invoice.print(order.getItems(), total, discount, finalAmount, paymentMode, deliveryPartner);
	        } catch (Exception e) {
	            System.out.println("Unable to print invoice: " + e.getMessage());
	        }
	    }
}
