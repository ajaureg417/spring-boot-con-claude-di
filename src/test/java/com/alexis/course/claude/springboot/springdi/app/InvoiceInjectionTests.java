package com.alexis.course.claude.springboot.springdi.app;

import static org.assertj.core.api.Assertions.assertThat;

import com.alexis.course.claude.springboot.springdi.app.models.Customer;
import com.alexis.course.claude.springboot.springdi.app.models.Invoice;
import com.alexis.course.claude.springboot.springdi.app.models.Item;
import com.alexis.course.claude.springboot.springdi.app.qualifiers.PurchaseLines;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class InvoiceInjectionTests {

    @Autowired
    private Invoice invoice;

    @Autowired
    private Customer customer;

    @Autowired
    @PurchaseLines
    private List<Item> invoiceItems;

    @Autowired
    @Qualifier("itemsInvoiceCsv")
    private List<Item> csvItems;

    @Autowired
    @Qualifier("itemsInvoiceSupermarket")
    private List<Item> supermarketItems;

    @Test
    void customerIsInjectedIntoInvoice() {
        assertThat(invoice.getCustomer()).isSameAs(customer);
        assertThat(invoice.getCustomer().getName()).isEqualTo("Juan");
        assertThat(invoice.getCustomer().getLastname()).isEqualTo("Pérez");
        assertThat(invoice.getDescription()).isEqualTo("Compras de oficina");
    }

    @Test
    void itemsAreReadFromJsonAndInjectedIntoInvoice() {
        assertThat(invoice.getItems()).hasSize(8);
        Item first = invoice.getItems().getFirst();
        assertThat(first.getProduct().getName()).isEqualTo("Notebook 14 pulgadas");
        assertThat(first.getQuantity()).isEqualTo(1);
        assertThat(first.getProduct().getCreateAt()).isNotNull();
        assertThat(first.getProduct().getUpdateAt()).isNotNull();
        assertThat(invoice.getItems().get(2).getProduct().getName()).isEqualTo("Teclado mecánico");
        // 899.99 + 2x320.00 + 2x45.50 + 3x20.00 + 210.00 + 2x35.90 + 10x5.25 + 6x3.75
        assertThat(invoice.getTotal()).isEqualByComparingTo(new BigDecimal("2047.79"));
    }

    @Test
    void supermarketItemsAreAvailableAsBean() {
        assertThat(supermarketItems).hasSize(5);
        assertThat(supermarketItems.getFirst().getProduct().getName()).isEqualTo("Leche entera 1 L");
        // 4 x 1.20 + 2 x 2.50 + 3 x 1.80 + 2 x 2.90 + 1 x 3.40
        BigDecimal total = supermarketItems.stream().map(Item::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        assertThat(total).isEqualByComparingTo("24.40");
        // la factura usa la lista del JSON, no la de supermercado
        assertThat(invoice.getItems()).isNotSameAs(supermarketItems);
    }

    @Test
    void customQualifierSelectsJsonItems() {
        // @PurchaseLines resuelve el bean itemsInvoiceJson y es la misma lista que recibe la factura
        assertThat(invoiceItems).hasSize(8);
        assertThat(invoice.getItems()).isSameAs(invoiceItems);
    }

    @Test
    void csvItemsAreReadFromFlatFile() {
        assertThat(csvItems).hasSize(10);
        Item first = csvItems.getFirst();
        assertThat(first.getProduct().getName()).isEqualTo("Lápiz grafito HB");
        assertThat(first.getProduct().getPrice()).isEqualByComparingTo("0.80");
        assertThat(first.getQuantity()).isEqualTo(12);
        assertThat(first.getProduct().getCreateAt()).isNotNull();
        assertThat(csvItems.getLast().getProduct().getName()).isEqualTo("Cinta adhesiva");
        BigDecimal total = csvItems.stream().map(Item::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        assertThat(total).isEqualByComparingTo("72.40");
        // la factura sigue usando la lista marcada con @PurchaseLines (JSON)
        assertThat(invoice.getItems()).isNotSameAs(csvItems);
    }
}
