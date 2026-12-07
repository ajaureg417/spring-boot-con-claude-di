package com.alexis.course.claude.springboot.springdi.app.services;

import com.alexis.course.claude.springboot.springdi.app.dto.InvoiceDto;
import com.alexis.course.claude.springboot.springdi.app.mappers.InvoiceMapper;
import com.alexis.course.claude.springboot.springdi.app.models.Invoice;
import org.springframework.stereotype.Service;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final Invoice invoice;
    private final InvoiceMapper invoiceMapper;

    public InvoiceServiceImpl(Invoice invoice, InvoiceMapper invoiceMapper) {
        this.invoice = invoice;
        this.invoiceMapper = invoiceMapper;
    }

    @Override
    public InvoiceDto getInvoice() {
        return invoiceMapper.toDto(invoice);
    }
}
