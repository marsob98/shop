package org.example.product;

public class Electronics extends AbstractProduct {



    public Electronics(String name, double price) {
        super(name, price);
    }

    @Override
    public ProductType getType() {
        return ProductType.ELECTRONIC;
    }
}
