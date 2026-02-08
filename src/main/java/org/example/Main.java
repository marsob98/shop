package org.example;

import org.example.product.Clothes;
import org.example.product.Electronics;
import org.example.product.Food;
import org.example.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        Product clothes = new Clothes("Bluza", 69.99, 5, "black");
        Product clothes1 = new Clothes("Spodnie", 69.99, 5, "black");

        Product electronics = new Electronics("TV", 2499.99);
        Product electronics1 = new Electronics("AGD", 2499.99);

        Product food = new Food("Kebab", 12.99);
        Product food1 = new Food("PIZZA", 12.99);




        Customer customer = new Customer();
        Customer customer1 = new Customer();

        customer.addProduct(clothes);
        customer.addProduct(electronics);
        customer.addProduct(food);

        customer1.addProduct(clothes1);
        customer1.addProduct(electronics1);
        customer1.addProduct(food1);

        customer.listProducts();
        System.out.println();
        customer1.listProducts();





    }
}