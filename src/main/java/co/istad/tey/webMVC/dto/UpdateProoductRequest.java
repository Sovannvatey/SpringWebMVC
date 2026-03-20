package co.istad.tey.webMVC.dto;

import java.math.BigDecimal;

public record UpdateProoductRequest(
        String name,
        BigDecimal price
) {
}
