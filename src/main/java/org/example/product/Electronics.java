package org.example.product;

import java.time.LocalDate;

public class Electronics extends AbstractProduct {
    private final int guarantee;
    private final LocalDate purchaseDate;


    public Electronics(String name, double price, int guarantee) {
        super(name, price);
        if (guarantee < 0) {
            throw new IllegalArgumentException("Podaj ilość miesięcy");
        }
        this.guarantee = guarantee;
        this.purchaseDate = LocalDate.now();
    }

    public LocalDate getWarrantyEndDate() {
        return purchaseDate.plusMonths(guarantee);
    }


    public boolean isUnderWarranty() {
        return LocalDate.now().isBefore(getWarrantyEndDate());
    }


    @Override
    public ProductType getType() {
        return ProductType.ELECTRONIC;
    }
}
