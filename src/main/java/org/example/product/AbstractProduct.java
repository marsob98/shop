package org.example.product;

public abstract class AbstractProduct implements Product {

    private String name;
    private double price;

    public AbstractProduct(String name, double price) {
        if (name == null) {
            throw new IllegalArgumentException("Wymagana poprawna nazwa");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Cena nie może być ujemna! ");
        }
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getName() {
        return name;
    }


}
