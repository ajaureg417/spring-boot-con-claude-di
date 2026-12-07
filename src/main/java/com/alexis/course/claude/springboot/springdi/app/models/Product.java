package com.alexis.course.claude.springboot.springdi.app.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Producto de un item de la factura. Es un POJO (no un bean): las instancias se crean en
 * {@code AppConfig}. Las fechas de auditoría no se exponen en la API.
 */
public class Product {

    private String name;
    private BigDecimal price;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    public Product() {
        this.createAt = LocalDateTime.now();
        this.updateAt = this.createAt;
    }

    public Product(String name, BigDecimal price) {
        this();
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        touch();
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
        touch();
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    private void touch() {
        this.updateAt = LocalDateTime.now();
    }
}
