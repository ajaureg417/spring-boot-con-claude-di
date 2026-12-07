package com.alexis.course.claude.springboot.springdi.app;

import static org.assertj.core.api.Assertions.assertThat;

import com.alexis.course.claude.springboot.springdi.app.models.Customer;
import com.alexis.course.claude.springboot.springdi.app.models.Invoice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class InvoiceInjectionTests {

    @Autowired
    private Invoice invoice;

    @Autowired
    private Customer customer;

    @Test
    void customerIsInjectedIntoInvoice() {
        assertThat(invoice.getCustomer()).isSameAs(customer);
        assertThat(invoice.getCustomer().getName()).isEqualTo("Juan");
        assertThat(invoice.getCustomer().getLastname()).isEqualTo("Pérez");
        assertThat(invoice.getDescription()).isEqualTo("Compras de oficina");
    }
}
