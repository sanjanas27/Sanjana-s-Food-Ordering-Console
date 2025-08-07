package com.foodorder.customer;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import com.foodorder.model.FoodItem;

public class Order {
	
	 private final Map<FoodItem, Integer> items = new LinkedHashMap<>();

	    public void addItem(FoodItem item, int quantity) {
	        try {
	            if (item == null) {
	                throw new NullPointerException("Food item cannot be null.");
	            }

	            if (quantity <= 0) {
	                throw new IllegalArgumentException("Quantity must be greater than zero.");
	            }

	            items.put(item, items.getOrDefault(item, 0) + quantity);
	        } catch (NullPointerException e) {
	            System.err.println("Error: " + e.getMessage());
	        } catch (IllegalArgumentException e) {
	            System.err.println("Error: " + e.getMessage());
	        } catch (Exception e) {
	            System.err.println("Unexpected error while adding item: " + e.getMessage());
	        }
	    }

	    public Map<FoodItem, Integer> getItems() {
	        return Collections.unmodifiableMap(items); 
	    }

	    public double getTotal() {
	        double total = 0;
	        try {
	            for (Map.Entry<FoodItem, Integer> entry : items.entrySet()) {
	                FoodItem item = entry.getKey();
	                Integer qty = entry.getValue();

	                if (item == null || qty == null) {
	                    throw new NullPointerException("Item or quantity is null.");
	                }

	                if (item.getPrice() < 0) {
	                    throw new IllegalArgumentException("Price cannot be negative.");
	                }

	                total += item.getPrice() * qty;
	            }
	        } catch (NullPointerException e) {
	            System.err.println("Calculation error: " + e.getMessage());
	        } catch (IllegalArgumentException e) {
	            System.err.println("Calculation error: " + e.getMessage());
	        } catch (Exception e) {
	            System.err.println("Unexpected error during total calculation: " + e.getMessage());
	        }
	        return total;
	    }

}
