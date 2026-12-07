package com.alexis.course.claude.springboot.springdi.app.dto;

import java.math.BigDecimal;

/** Producto expuesto en la API (sin fechas de auditoría createAt/updateAt). */
public record ProductDto(String name, BigDecimal price) {
}
