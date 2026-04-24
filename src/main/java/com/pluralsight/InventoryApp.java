package com.pluralsight;
import java.util.*;
import java.io.*;
public class InventoryApp {

    public static void main(String[] args) {
        HashMap<String, ArrayList<Product>> inventory = new HashMap<>();

        loadInventory(inventory);

        Scanner sc = new Scanner(System.in);
        String input;

        System.out.println("=== Inventory Search ===");

        while (true) {
            System.out.println("\nEnter product to search (or 'exit): ");
            input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")){
                break;
            }
            searchProducts(inventory,input);
        }
        sc.close();
        System.out.println("Goodbye");
    }


}
