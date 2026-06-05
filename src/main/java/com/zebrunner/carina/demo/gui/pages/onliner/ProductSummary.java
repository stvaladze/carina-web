package com.zebrunner.carina.demo.gui.pages.onliner;

public class ProductSummary {

    private final String title;
    private final String price;

    public ProductSummary(String title, String price) {
        this.title = title;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getPrice() {
        return price;
    }
}