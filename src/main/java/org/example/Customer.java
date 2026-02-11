package org.example;

import org.example.product.Product;

import java.util.HashMap;
import java.util.Map;

public class Customer  {

    private static int nextId = 1;
    private final int id;

    public Customer() {
        this.id = nextId;
        nextId++;
    }

    Map<Product, Integer> cart = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        if (cart.containsKey(product)) {
            cart.put(product, cart.get(product) + quantity);
        } else {
            cart.put(product, quantity);
        }
    }

    public void listProducts() {
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            Product k = entry.getKey();
            Integer v = entry.getValue();
            System.out.println(k.getName() + " - " + k.getPrice() + " zł" + " x " + entry.getValue());
        }
    }

    private double calculateTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        String stringTotal = String.format("%.2f", total);
        return  Double.parseDouble(stringTotal);
    }

    public void finishShopping() {
        System.out.println("Do zapłaty " + calculateTotal());
        cart.clear();

    }



    public void deleteProduct(Product product) {
        if (cart.get(product) == 1) {
            cart.remove(product);
        } else {
            cart.put(product, cart.get(product) - 1);
        }
    }


    public int getId() {
        return id;
    }



}
