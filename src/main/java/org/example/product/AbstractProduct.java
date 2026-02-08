package org.example.product;

public abstract class AbstractProduct implements Product {

    String name;
    double price;
    int amount;

    public AbstractProduct(String name, double price) {
        this.name = name;
        this.price = price;
        amount += 1;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int GetAmount() {
        return amount;
    }

//    @Override
//    public ProductType getType() {
//        return null;
//    }
}
