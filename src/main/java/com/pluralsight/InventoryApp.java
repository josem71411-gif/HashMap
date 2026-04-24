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
            System.out.println("\nEnter product to search (or 'exit'): ");
            input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            searchProducts(inventory, input);
        }
        sc.close();
        System.out.println("Goodbye");
    }

    public static void loadInventory(HashMap<String, ArrayList<Product>> inventory) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("inventory.csv"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                String id = parts[0];
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);

                Product product = new Product(id, name, price);

                String key = name.toLowerCase();

                if (!inventory.containsKey(key)) {
                    inventory.put(key, new ArrayList<>());
                }
                inventory.get(key).add(product);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error loading inventory file.");
        }
    }

    public static void searchProducts(HashMap<String, ArrayList<Product>> inventory, String searchTerm) {
        boolean found = false;

        searchTerm = searchTerm.toLowerCase();

        for (String key : inventory.keySet()) {
            if (key.contains(searchTerm)) {
                for (Product p : inventory.get(key)) {
                    System.out.println(p);
                }
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching products found.");
        }
    }
}
