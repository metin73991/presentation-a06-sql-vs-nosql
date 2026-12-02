package com.vistula.catalogue.api;

import java.util.HashMap;
import java.util.Map;

public class ProductRequest {
    private String name;
    private String category;
    private Double price;
    private Map<String, Object> attributes = new HashMap<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Map<String, Object> getAttributes() { return attributes; }
    public void setAttributes(Map<String, Object> attributes) { this.attributes = attributes; }
}