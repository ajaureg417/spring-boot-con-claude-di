package com.alexis.course.claude.springboot.springdi.app.config;

import com.alexis.course.claude.springboot.springdi.app.models.Item;
import com.alexis.course.claude.springboot.springdi.app.models.Product;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Registra como beans las listas de items disponibles para la factura. Hay más de un bean de tipo
 * {@code List<Item>}, así que {@code Invoice} elige uno por nombre con {@code @Qualifier}.
 */
@Configuration
public class AppConfig {

    /** Compras de oficina. */
    @Bean
    List<Item> itemsInvoice() {
        Product monitor = new Product("Monitor 24 pulgadas", new BigDecimal("250.00"));
        Product keyboard = new Product("Teclado mecanico", new BigDecimal("45.50"));
        Product mouse = new Product("Mouse inalambrico", new BigDecimal("20.00"));
        return List.of(
                new Item(monitor, 2),
                new Item(keyboard, 1),
                new Item(mouse, 3));
    }

    /** Compras de supermercado. */
    @Bean
    List<Item> itemsInvoiceSupermarket() {
        Product milk = new Product("Leche entera 1 L", new BigDecimal("1.20"));
        Product bread = new Product("Pan integral", new BigDecimal("2.50"));
        Product rice = new Product("Arroz 1 kg", new BigDecimal("1.80"));
        Product apples = new Product("Manzanas 1 kg", new BigDecimal("2.90"));
        Product eggs = new Product("Huevos docena", new BigDecimal("3.40"));
        return List.of(
                new Item(milk, 4),
                new Item(bread, 2),
                new Item(rice, 3),
                new Item(apples, 2),
                new Item(eggs, 1));
    }
}
