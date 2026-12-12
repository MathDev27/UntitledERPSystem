package com.mathdev.erp.product.model;
import java.math.BigDecimal;

public class Product {
    private Long id;
    private String name;
    private String category;
    private BigDecimal salePrice;
    private BigDecimal costPrice;
    private String barcode;
    private String description;
    private boolean active;

    public Product(String name, String category, BigDecimal salePrice, BigDecimal costPrice, String barcode, String description){
        setName(name);
        setCategory(category);
        setSalePrice(salePrice);
        setCostPrice(costPrice);
        setBarcode(barcode);
        setDescription(description);
        this.active = true;
    }

    public Long getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getCategory(){
        return this.category;
    }

    public BigDecimal getSalePrice(){
        return this.salePrice;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public String getBarcode(){
        return barcode;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public void setName(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Invalid product name");
        }
        this.name = name.strip();
    }

    public void setCategory(String category){
        if (category == null || category.isBlank()){
            throw new IllegalArgumentException("Invalid category name");
        }

        this.category = category.strip();
    }

    public void setSalePrice(BigDecimal salePrice){
        if (salePrice == null || salePrice.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Invalid sale price");
        }

        this.salePrice = salePrice;
    }

    public void setCostPrice(BigDecimal costPrice){
        if (costPrice == null || costPrice.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Invalid cost price");
        }

        this.costPrice = costPrice;
    }

    public void setBarcode(String barcode){
        if (barcode != null && !barcode.matches("\\d{8}|\\d{12,14}")){
            throw new IllegalArgumentException("Invalid barcode");
        }

        this.barcode = barcode;
    }

    public void setDescription(String description){
        if (description != null){
            description = description.strip();
        }

        this.description = description;
    }

    public void activate(){
        this.active = true;
    }

    public void deactivate(){
        this.active = false;
    }

    @Override
    public String toString(){
        return "Id: " + this.id +
                "\nName: " + this.name +
                "\nCategory: " + this.category +
                "\nSale Price: " + this.salePrice +
                "\nCost Price: " + this.costPrice +
                "\nBarcode: " + this.barcode +
                "\nDescription: " + this.description +
                "\nActive: " + this.active;
    }

}
