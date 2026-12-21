package com.ltp.globalsuperstore;

import java.util.Date;
import java.util.UUID;
import javax.validation.constraints.*;

import org.springframework.format.annotation.DateTimeFormat;

public class Item {

    @NotBlank(message = "Please select a category")
    private String category;
    @NotBlank(message = "Name cannot be blank")
    private String name;
    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price cannot be negative")
    private Double price;
    @NotNull(message = "Discount is required")
    @Min(value = 0, message = "Discount cannot be negative")
    private Double discount;
    @NotNull(message = "Order date is required")
    @Past(message = "Date must be of the past")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    private String id;

    public Item() {
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getDiscount() {
        return this.discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Date getDate() {
        return this.date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

}
