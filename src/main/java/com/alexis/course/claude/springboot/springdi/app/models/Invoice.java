package com.alexis.course.claude.springboot.springdi.app.models;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Factura. Es un componente de Spring que recibe por constructor el {@link Customer} y la lista de
 * {@link Item}. {@code AppConfig} define tres listas ({@code itemsInvoice}: oficina,
 * {@code itemsInvoiceSupermarket}: supermercado, {@code itemsInvoiceJson}: leída de
 * {@code json/items.json}); el {@code @Qualifier} elige cuál usar.
 */
@Component
public class Invoice {

    private final Customer customer;
    private final List<Item> items;

    @Value("${invoice.description}")
    private String description;

    Invoice(Customer customer, @Qualifier("itemsInvoiceJson") List<Item> items) {
        this.customer = customer;
        this.items = items;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Item> getItems() {
        return items;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /** Total de la factura: suma de los importes de cada item. */
    public BigDecimal getTotal() {
        return items.stream()
                .map(Item::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
