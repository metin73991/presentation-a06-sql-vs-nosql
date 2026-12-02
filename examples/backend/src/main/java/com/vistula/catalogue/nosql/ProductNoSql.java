package com.vistula.catalogue.nosql;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.HashMap;
import java.util.Map;

@Document(collection = "products")
public class ProductNoSql {

    @Id
    private String id;

    private String name;
    private String category;
    private Double price;

    // Flexible schema: laptops can have RAM/CPU, books can have Author/Pages
    private Map<String, Object> attributes = new HashMap<>();

    public ProductNoSql() {}

    public ProductNoSql(String name, String category, Double price, Map<String, Object> attributes) {
        this.name = name;
        this.category = category;
        this.price = price;
        if (attributes != null) {
            this.attributes = attributes;
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Map<String, Object> getAttributes() { return attributes; }
    public void setAttributes(Map<String, Object> attributes) { this.attributes = attributes; }
}