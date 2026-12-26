package ecommerce.src.com.shop.model;

public class Product {
    private String name;
    public String getName(){return this.name;}
    public void setName(String name){this.name = name;}
    public int id;
    private double price;
    public double getPrice(){return this.price;}
    public void setPrice(double price){this.price = price;}
    private int quantity;
    public int getQuantity(){return this.quantity;}
    public void setQuantity(int quantity){this.quantity = quantity;}
}
