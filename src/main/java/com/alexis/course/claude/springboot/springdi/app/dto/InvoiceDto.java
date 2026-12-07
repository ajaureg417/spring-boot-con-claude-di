package com.alexis.course.claude.springboot.springdi.app.dto;

import java.math.BigDecimal;
import java.util.List;

public record InvoiceDto(String description, CustomerDto customer, List<ItemDto> items, BigDecimal total) {
}
