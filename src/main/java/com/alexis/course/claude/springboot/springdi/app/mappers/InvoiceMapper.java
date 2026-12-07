package com.alexis.course.claude.springboot.springdi.app.mappers;

import com.alexis.course.claude.springboot.springdi.app.dto.CustomerDto;
import com.alexis.course.claude.springboot.springdi.app.dto.InvoiceDto;
import com.alexis.course.claude.springboot.springdi.app.dto.ItemDto;
import com.alexis.course.claude.springboot.springdi.app.dto.ProductDto;
import com.alexis.course.claude.springboot.springdi.app.models.Customer;
import com.alexis.course.claude.springboot.springdi.app.models.Invoice;
import com.alexis.course.claude.springboot.springdi.app.models.Item;
import com.alexis.course.claude.springboot.springdi.app.models.Product;
import org.springframework.stereotype.Component;

@Component
public class InvoiceMapper {

    public InvoiceDto toDto(Invoice invoice) {
        return new InvoiceDto(
                invoice.getDescription(),
                toDto(invoice.getCustomer()),
                invoice.getItems().stream().map(this::toDto).toList(),
                invoice.getTotal());
    }

    public CustomerDto toDto(Customer customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerDto(customer.getName(), customer.getLastname());
    }

    public ItemDto toDto(Item item) {
        return new ItemDto(toDto(item.getProduct()), item.getQuantity(), item.getTotal());
    }

    /** No copia createAt/updateAt: son campos de auditoría y no salen en la API. */
    public ProductDto toDto(Product product) {
        return new ProductDto(product.getName(), product.getPrice());
    }
}
