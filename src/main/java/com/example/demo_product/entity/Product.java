package com.example.demo_product.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    private String proName;

    @Column(name = "order_num")
    private Integer order;

    private Boolean isActive;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public Integer getOrder() {
        return order;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public Product(Integer productId, String proName, Integer order, Boolean isActive) {
        this.productId = productId;
        this.proName = proName;
        this.order = order;
        this.isActive = isActive;
    }

    public Product() {
    }
}
