package org.example.product;

public class Clothes extends  AbstractProduct {
    int size;
    String color;


    public Clothes(String name, double price, int size, String color) {
        super(name, price);
        this.size = size;
        this.color = color;
    }

    @Override
    public ProductType getType() {
        return ProductType.CLOTHES;
    }
}
