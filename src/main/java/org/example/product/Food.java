package org.example.product;

public class Food extends AbstractProduct {


    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public ProductType getType() {
        return ProductType.FOOD;
    }
}
