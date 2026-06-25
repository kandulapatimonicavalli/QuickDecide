package com.quickdecide;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String cuisineType;
    private int priceRating;

    // JPA requires a no argument constructor-- to create an empty object to fill data in later
    public Restaurant(){
    }

    //option: handy wen creating a new restaurant in the code
    public Restaurant(String name, String cuisineType, int priceRating){
        this.name= name;
        this.cuisineType = cuisineType;
        this.priceRating = priceRating;
    }

    //getters and setters

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name= name;
    }

    public int getPriceRating(){
        return priceRating;
    }

    public void setPriceRating(int priceRating){
        this.priceRating = priceRating;
    }

    public String getCuisineType(){
        return cuisineType;
    }
    public void setCuisineType(String cuisineType){
        this.cuisineType= cuisineType;
    }

}
