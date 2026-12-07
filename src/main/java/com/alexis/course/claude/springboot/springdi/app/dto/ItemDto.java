package com.alexis.course.claude.springboot.springdi.app.dto;

import java.math.BigDecimal;

public record ItemDto(ProductDto product, Integer quantity, BigDecimal total) {
}
