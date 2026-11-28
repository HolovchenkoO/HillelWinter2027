package org.example;


import java.time.LocalDate;

public class Product {
    private final int id;
    private final String type;
    private double price;
    private final boolean discount;
    private final LocalDate createDate;

    public Product(int id, String type, double price, boolean discount, LocalDate createDate) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.discount = discount;
        this.createDate = createDate;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isDiscount() {
        return discount;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    @Override
    public String toString() {
        return "Product{" +
                "id" + id +
                ", type = " + type + '\'' +
                ", price = " + price +
                ", discount = " + discount +
                ", create Date = " + createDate +
                '}';
    }


}