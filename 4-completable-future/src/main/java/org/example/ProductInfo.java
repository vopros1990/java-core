package org.example;

import java.util.Objects;

public class ProductInfo {

    private String name;
    private double price;
    private String description;
    private double rating;

    public ProductInfo() {}

    public ProductInfo(String name, double price, String description, double rating) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.rating = rating;
    }

    @Override
    public String toString() {

        return "ProductInfo{name='" + name +
                "', price=" + price +
                ", description='" + description +
                "', rating=" + rating + "}";

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductInfo that = (ProductInfo) o;
        return Double.compare(price, that.price) == 0 && Double.compare(rating, that.rating) == 0 && Objects.equals(name, that.name) && Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, description, rating);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public double getRating() {
        return rating;
    }
}
