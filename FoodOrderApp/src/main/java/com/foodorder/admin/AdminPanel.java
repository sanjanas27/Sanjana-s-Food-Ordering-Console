package com.foodorder.admin;

import java.util.List;
import java.util.Scanner;

import com.foodorder.model.FoodItem;

public class AdminPanel {

	public static void showAdminPanel() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\n--- Admin Panel ---");
                System.out.println("1. Show Menu");
                System.out.println("2. Add Item to Menu");
                System.out.println("3. Remove Item from Menu");
                System.out.println("4. Update Item Price");
                System.out.println("5. Exit to Main Menu");
                System.out.print("Enter choice: ");

                String input = sc.nextLine();
                int choice = validateIntegerInput(input, 1, 5);

                switch (choice) {
                    case 1:
                        MenuManager.showMenu();
                        break;

                    case 2:
                        while (true) {
                            try {
                                System.out.print("Enter item name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter item price (whole rupees only): ");
                                String priceInput = sc.nextLine();
                                int price = validateWholeRupeeInput(priceInput);

                                MenuManager.addItem(name, price);
                                break;

                            } catch (IllegalArgumentException e) {
                                System.out.println(" " + e.getMessage());
                            } catch (Exception e) {
                                System.out.println(" " + e.getMessage());
                                break;
                            }
                        }
                        break;

                    case 3:
                        List<FoodItem> menuToRemove = MenuManager.getMenu();
                        if (menuToRemove == null || menuToRemove.isEmpty()) {
                            System.out.println(" Menu is empty.");
                            break;
                        }
                        MenuManager.showMenu();
                        while (true) {
                            try {
                                System.out.print("Enter item number to remove: ");
                                String removeInput = sc.nextLine();
                                int removeIndex = validateIntegerInput(removeInput, 1, menuToRemove.size());

                                String itemNameToRemove = menuToRemove.get(removeIndex - 1).getName();
                                MenuManager.removeItem(itemNameToRemove);
                                break;

                            } catch (IllegalArgumentException e) {
                                System.out.println(" " + e.getMessage());
                            } catch (Exception e) {
                                System.out.println(" " + e.getMessage());
                                break;
                            }
                        }
                        break;

                    case 4:
                        List<FoodItem> menuToUpdate = MenuManager.getMenu();
                        if (menuToUpdate == null || menuToUpdate.isEmpty()) {
                            System.out.println("Menu is empty.");
                            break;
                        }
                        MenuManager.showMenu();
                        while (true) {
                            try {
                                System.out.print("Enter item number to update price: ");
                                String updateInput = sc.nextLine();
                                int updateIndex = validateIntegerInput(updateInput, 1, menuToUpdate.size());

                                String itemNameToUpdate = menuToUpdate.get(updateIndex - 1).getName();

                                System.out.print("Enter new price (whole rupees only): ");
                                String newPriceInput = sc.nextLine();
                                int newPrice = validateWholeRupeeInput(newPriceInput);

                                MenuManager.updatePrice(itemNameToUpdate, newPrice);
                                break;

                            } catch (IllegalArgumentException e) {
                                System.out.println(" " + e.getMessage());
                            } catch (Exception e) {
                                System.out.println(" " + e.getMessage());
                                break;
                            }
                        }
                        break;

                    case 5:
                        return;
                }

            } catch (IllegalArgumentException e) {
                System.out.println(" " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    
    private static int validateIntegerInput(String input, int min, int max) {
        try {
            double doubleVal = Double.parseDouble(input);

            if (doubleVal % 1 != 0) {
                throw new IllegalArgumentException("Please enter a whole number.");
            }

            int intVal = (int) doubleVal;

            if (intVal < min || intVal > max) {
                throw new IllegalArgumentException("Invalid option. Choose between " + min + " and " + max + ".");
            }

            return intVal;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid input. Please enter a number.");
        }
    }

    
    private static int validateWholeRupeeInput(String input) {
        try {
            double price = Double.parseDouble(input);
            if (price < 0) {
                throw new IllegalArgumentException("Price cannot be negative.");
            }
            if (price % 1 != 0) {
                throw new IllegalArgumentException("Please enter whole rupees only (no paise).");
            }
            return (int) price;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid price. Please enter numbers only.");
        }
    }
}
