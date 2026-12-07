package com.alexis.course.claude.springboot.springdi.app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class InvoiceControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void showReturnsInvoiceWithInjectedCustomer() throws Exception {
        String body = mockMvc.perform(get("/api/invoices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Compras de oficina"))
                .andExpect(jsonPath("$.customer.name").value("Juan"))
                .andExpect(jsonPath("$.items.length()").value(8))
                .andExpect(jsonPath("$.items[0].product.name").value("Notebook 14 pulgadas"))
                .andExpect(jsonPath("$.items[0].quantity").value(1))
                .andExpect(jsonPath("$.items[0].product.createAt").doesNotExist())
                .andExpect(jsonPath("$.items[0].product.updateAt").doesNotExist())
                .andExpect(jsonPath("$.total").value(2047.79))
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);

        // El JSON se escribe en UTF-8; se lee así para comparar correctamente los acentos.
        assertThat(body).contains("\"lastname\":\"Pérez\"");
    }
}
