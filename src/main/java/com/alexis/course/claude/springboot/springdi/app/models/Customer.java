package com.alexis.course.claude.springboot.springdi.app.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Cliente de la factura. Es un componente de Spring (bean singleton) y sus datos
 * se leen desde application.properties.
 */
@Component
public class Customer {

    @Value("${customer.name}")
    private String name;

    @Value("${customer.lastname}")
    private String lastname;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
}
