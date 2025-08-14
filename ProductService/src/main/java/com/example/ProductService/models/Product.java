package com.example.ProductService.models;
import jakarta.persistence.CascadeType;
import jakarta. persistence.Entity;
import jakarta.persistence.ManyToOne;



@Entity
public class Product  extends BaseModel {
//    private long id ;
    private String title ;
    private Double price ;

    @ManyToOne(cascade = CascadeType.PERSIST)
    private Category category;

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
