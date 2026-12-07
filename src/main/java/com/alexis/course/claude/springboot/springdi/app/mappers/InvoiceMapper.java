package com.alexis.course.claude.springboot.springdi.app.mappers;

import com.alexis.course.claude.springboot.springdi.app.dto.CustomerDto;
import com.alexis.course.claude.springboot.springdi.app.dto.InvoiceDto;
import com.alexis.course.claude.springboot.springdi.app.models.Customer;
import com.alexis.course.claude.springboot.springdi.app.models.Invoice;
import org.springframework.stereotype.Component;

@Component
public class InvoiceMapper {

    public InvoiceDto toDto(Invoice invoice) {
        return new InvoiceDto(invoice.getDescription(), toDto(invoice.getCustomer()));
    }

    public CustomerDto toDto(Customer customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerDto(customer.getName(), customer.getLastname());
    }
}
