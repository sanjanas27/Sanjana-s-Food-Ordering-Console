package com.foodorder.model;

import java.util.Map;

public class Invoice {

	
	 public static void print(Map<FoodItem, Integer> items, double total, double discount,
             double finalAmount, String paymentMode, String deliveryPartner) {
try {
System.out.println("\n---------------INVOICE -----------------");


if (items == null || items.isEmpty()) {
System.out.println("No items to display in the invoice.");
return;
}

for (Map.Entry<FoodItem, Integer> entry : items.entrySet()) {
FoodItem item = entry.getKey();
int qty = entry.getValue();


if (item == null || item.getName() == null) {
    System.out.println("Invalid food item found. Skipping...");
    continue;
}

if (qty <= 0) {
    System.out.println("Invalid quantity for item: " + item.getName());
    continue;
}

double price = item.getPrice() * qty;

if (Double.isNaN(price) || Double.isInfinite(price)) {
    throw new ArithmeticException("Invalid price calculated for: " + item.getName());
}

System.out.println(item.getName() + " x" + qty + " - Rs" + price);
}

System.out.println("-------------------");

System.out.println("Total: Rs" + total);
System.out.println("Discount: Rs" + discount);
System.out.println("Final Amount: Rs" + finalAmount);
System.out.println("Payment Mode: " + (paymentMode != null ? paymentMode : "Not specified"));
System.out.println("Delivery Partner: " + (deliveryPartner != null ? deliveryPartner : "Not specified"));
System.out.println("---------------------");

} catch (ArithmeticException ae) {
System.out.println("Arithmetic error: " + ae.getMessage());
} catch (NullPointerException ne) {
System.out.println("Null value found: " + ne.getMessage());
} catch (Exception e) {
System.out.println("An unexpected error occurred while generating invoice: " + e.getMessage());
}
}
}
