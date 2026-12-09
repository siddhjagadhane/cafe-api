package com.siddharth.cafe_api;

public class MenuProduct {
    private String name;
    private String category;
    private double price;

    public MenuProduct(){

    }

    public MenuProduct(String name,String category,double price){
        this.name = name;
        this.category = category;
        this.price = price;
    }
    public String getName(){
        return name;
    }
    public void setName(){
        this.name = name;
    }
    public String getCategory(){
        return category;
    }
    public void setCategory(){
        this.category = category;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
}
