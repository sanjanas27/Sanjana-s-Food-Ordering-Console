package com.foodorder.admin;

import java.util.ArrayList;
import java.util.List;

import com.foodorder.model.FoodItem;

public class MenuManager {
	
private static List<FoodItem> menu = new ArrayList<>();

    
    static {
        try {
            addItem("Burger", 120);
            addItem("Pizza", 250);
            addItem("Pasta", 180);
            addItem("Coke", 60);
            addItem("Ice Cream", 90);
        } catch (Exception e) {
            System.err.println("Error initializing menu: " + e.getMessage());
        }
    }

  
    public static List<FoodItem> getMenu() {
        return menu;
    }

    
    public static void addItem(String name, double price) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be null or empty.");
        }

        if (price <= 0 || price % 1 != 0) {
            throw new IllegalArgumentException("Price must be a positive whole number (no paise).");
        }

        for (FoodItem item : menu) {
            if (item.getName().equalsIgnoreCase(name.trim())) {
                throw new Exception("Item '" + name + "' already exists in the menu.");
            }
        }

        menu.add(new FoodItem(name.trim(), price));
        System.out.println(" '" + name + "' added to the menu.");
    }

    
    public static void showMenu() {
        try {
            if (menu.isEmpty()) {
                System.out.println("Menu is currently empty.");
                return;
            }

            System.out.println("\nCurrent Menu:");
            int index = 1;
            for (FoodItem item : menu) {
                System.out.println(index++ + ". " + item);
            }
        } catch (Exception e) {
            System.err.println("Error displaying menu: " + e.getMessage());
        }
    }

    
    public static void removeItem(String name) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty.");
        }

        boolean removed = menu.removeIf(item -> item.getName().equalsIgnoreCase(name.trim()));
        if (removed) {
            System.out.println(" '" + name + "' removed from the menu.");
        } else {
            throw new Exception("Item '" + name + "' not found in the menu.");
        }
    }

    public static void updatePrice(String name, double newPrice) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty.");
        }

        if (newPrice <= 0 || newPrice % 1 != 0) {
            throw new IllegalArgumentException("Price must be a positive whole number (no paise).");
        }

        boolean found = false;
        for (FoodItem item : menu) {
            if (item.getName().equalsIgnoreCase(name.trim())) {
                item.setPrice(newPrice);
                found = true;
                System.out.println("Price of '" + name + "' updated to Rs" + (int)newPrice);
                break;
            }
        }

        if (!found) {
            throw new Exception("Item '" + name + "' not found in the menu.");
        }
    }

}
