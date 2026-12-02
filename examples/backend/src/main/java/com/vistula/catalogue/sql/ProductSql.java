package com.vistula.catalogue.sql;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
public class ProductSql {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private Double price;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<ProductAttributeSql> attributes = new ArrayList<>();

    public ProductSql() {}

    public ProductSql(String name, String category, Double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public void addAttribute(String key, String value) {
        ProductAttributeSql attr = new ProductAttributeSql(key, value, this);
        this.attributes.add(attr);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public List<ProductAttributeSql> getAttributes() { return attributes; }
    public void setAttributes(List<ProductAttributeSql> attributes) {
        this.attributes = attributes;
        if (attributes != null) {
            for (ProductAttributeSql attr : attributes) {
                attr.setProduct(this);
            }
        }
    }
}