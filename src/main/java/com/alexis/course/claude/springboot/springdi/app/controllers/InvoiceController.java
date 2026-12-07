package com.alexis.course.claude.springboot.springdi.app.controllers;

import com.alexis.course.claude.springboot.springdi.app.dto.InvoiceDto;
import com.alexis.course.claude.springboot.springdi.app.services.InvoiceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping
    public InvoiceDto show() {
        return invoiceService.getInvoice();
    }
}
