package org.example.product;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Food extends AbstractProduct {
    private final LocalDate expirationDate;



    public Food(String name, double price, LocalDate expirationDate) {
        super(name, price);
        if (expirationDate == null) {
            throw new IllegalArgumentException("Zły format");
        }
        if (expirationDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Produkt jest przeterminowany");
        }

        this.expirationDate = expirationDate;

    }

    @Override
    public ProductType getType() {
        return ProductType.FOOD;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expirationDate);
    }

    public long dayToExpire() {
        return LocalDate.now().until(expirationDate, ChronoUnit.DAYS);
    }
}
