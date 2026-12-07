package com.alexis.course.claude.springboot.springdi.app.config;

import com.alexis.course.claude.springboot.springdi.app.models.Item;
import com.alexis.course.claude.springboot.springdi.app.models.Product;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Registra como bean la lista de items que se inyecta en la factura.
 */
@Configuration
public class AppConfig {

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
}
