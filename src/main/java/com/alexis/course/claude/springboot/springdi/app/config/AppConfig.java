package com.alexis.course.claude.springboot.springdi.app.config;

import com.alexis.course.claude.springboot.springdi.app.models.Item;
import com.alexis.course.claude.springboot.springdi.app.models.Product;
import com.alexis.course.claude.springboot.springdi.app.qualifiers.PurchaseLines;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

/**
 * Registra como beans las listas de items disponibles para la factura. Hay más de un bean de tipo
 * {@code List<Item>}; la que recibe {@code Invoice} es la marcada con el calificador propio
 * {@link PurchaseLines}. Para cambiarla, mueve {@code @PurchaseLines} a otro de estos métodos.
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

    /**
     * Items leídos desde {@code classpath:json/items.json} con el {@link JsonMapper} (Jackson) que
     * configura Spring Boot. Es la lista que usa la factura (marcada con {@link PurchaseLines}).
     */
    @Bean
    @PurchaseLines
    List<Item> itemsInvoiceJson(@Value("classpath:json/items.json") Resource itemsJson, JsonMapper jsonMapper) {
        try (InputStream in = itemsJson.getInputStream()) {
            return List.copyOf(jsonMapper.readValue(in, new TypeReference<List<Item>>() { }));
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer " + itemsJson.getDescription(), e);
        }
    }

    /**
     * Items leídos desde el archivo plano {@code classpath:csv/items.csv} (UTF-8, separado por comas,
     * con cabecera {@code name,price,quantity}). Las líneas vacías se ignoran.
     */
    @Bean
    List<Item> itemsInvoiceCsv(@Value("classpath:csv/items.csv") Resource itemsCsv) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(itemsCsv.getInputStream(), StandardCharsets.UTF_8))) {
            List<Item> items = new ArrayList<>();
            String line = reader.readLine(); // cabecera
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                items.add(parseCsvLine(line, lineNumber));
            }
            return List.copyOf(items);
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer " + itemsCsv.getDescription(), e);
        }
    }

    private static Item parseCsvLine(String line, int lineNumber) {
        String[] columns = line.split(",", -1);
        if (columns.length != 3) {
            throw new IllegalStateException(
                    "csv/items.csv línea " + lineNumber + ": se esperaban 3 columnas (name,price,quantity)");
        }
        try {
            Product product = new Product(columns[0].trim(), new BigDecimal(columns[1].trim()));
            return new Item(product, Integer.valueOf(columns[2].trim()));
        } catch (NumberFormatException e) {
            throw new IllegalStateException(
                    "csv/items.csv línea " + lineNumber + ": precio o cantidad no numéricos", e);
        }
    }
}
