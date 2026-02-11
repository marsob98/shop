package org.example;

import org.example.product.Clothes;
import org.example.product.Electronics;
import org.example.product.Food;
import org.example.product.Product;

import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {


        Product clothes = new Clothes("Bluza", 69.99, 5, "black");
        Product clothes1 = new Clothes("Spodnie", 69.99, 5, "black");

        Product electronics = new Electronics("TV", 2499.99, 30);
        Product electronics1 = new Electronics("AGD", 2499.99, 30);

        LocalDate waznosc = LocalDate.now().plusDays(10);

        Food food = new Food("Kebab", 12.99, waznosc);
        Product food1 = new Food("PIZZA", 12.99, waznosc);






        Customer customer = new Customer();
        Customer customer1 = new Customer();
        Customer customer2 = new Customer();


        customer.addProduct(clothes, 2);
        customer.addProduct(electronics, 2);
        customer.addProduct(food, 2);

        customer1.addProduct(clothes1, 1);
        customer1.addProduct(electronics1, 1);
        customer1.addProduct(food1, 1);

        customer.listProducts();
        customer1.listProducts();

        customer.finishShopping();
        customer1.finishShopping();

        customer.listProducts();
        customer1.listProducts();




        customer.listProducts();
        System.out.println();
        customer1.listProducts();


        System.out.println(food.getExpirationDate());

        customer.finishShopping();
        customer1.finishShopping();





    }
}