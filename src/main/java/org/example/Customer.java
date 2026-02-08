package org.example;

import org.example.product.Product;

import java.util.HashMap;
import java.util.Map;

public class Customer  {

    int id;

    public Customer() {
        id += 1;
    }

    Map<String, Product> cart = new HashMap<>();

    public void addProduct(Product product) {
        cart.put(product.getName(), product);
    }

    public void listProducts() {
        for (String product : cart.keySet()) {
            System.out.println(product + " " + cart.get(product).getPrice());
        }
    }

    public void deleteProduct() {

    }

    public void finishShopping() {

    }

    public int getId() {
        return id;
    }



}
