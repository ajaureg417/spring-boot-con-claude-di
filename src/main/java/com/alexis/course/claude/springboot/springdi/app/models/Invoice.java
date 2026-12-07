package com.alexis.course.claude.springboot.springdi.app.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Factura. Es un componente de Spring y recibe el {@link Customer} por inyección de dependencias
 * mediante atributo (field injection con {@code @Autowired}).
 */
@Component
public class Invoice {

    private final Customer customer;

    @Value("${invoice.description}")
    private String description;

    Invoice(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
