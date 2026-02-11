package org.example.product;

public class Clothes extends  AbstractProduct {
    private int size;
    private String color;


    public Clothes(String name, double price, int size, String color) {
        super(name, price);
        this.size = size;
        this.color = color;
    }

    @Override
    public ProductType getType() {
        return ProductType.CLOTHES;
    }

    public int getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }
}
