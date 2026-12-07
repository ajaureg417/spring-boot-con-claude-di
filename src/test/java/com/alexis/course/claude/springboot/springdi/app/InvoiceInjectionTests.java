package com.alexis.course.claude.springboot.springdi.app;

import static org.assertj.core.api.Assertions.assertThat;

import com.alexis.course.claude.springboot.springdi.app.models.Customer;
import com.alexis.course.claude.springboot.springdi.app.models.Invoice;
import java.math.BigDecimal;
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

    @Test
    void itemsAreInjectedIntoInvoice() {
        assertThat(invoice.getItems()).hasSize(3);
        assertThat(invoice.getItems().getFirst().getProduct().getName()).isEqualTo("Monitor 24 pulgadas");
        assertThat(invoice.getItems().getFirst().getProduct().getCreateAt()).isNotNull();
        assertThat(invoice.getItems().getFirst().getTotal()).isEqualByComparingTo("500.00");
        // 2 x 250.00 + 1 x 45.50 + 3 x 20.00
        assertThat(invoice.getTotal()).isEqualByComparingTo(new BigDecimal("605.50"));
    }
}
