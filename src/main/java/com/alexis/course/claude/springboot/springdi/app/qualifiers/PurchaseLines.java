package com.alexis.course.claude.springboot.springdi.app.qualifiers;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.beans.factory.annotation.Qualifier;

/**
 * Calificador propio que marca la lista de líneas de compra (items) que recibe la factura.
 *
 * <p>Al estar meta-anotada con {@link Qualifier}, Spring la trata como un calificador: se marca con
 * {@code @PurchaseLines} el {@code @Bean} que produce la lista y el punto de inyección que la recibe,
 * y Spring empareja ambos sin depender del nombre del método (a diferencia de
 * {@code @Qualifier("itemsInvoiceJson")}, que se rompe si el método se renombra).
 */
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Qualifier
public @interface PurchaseLines {
}
