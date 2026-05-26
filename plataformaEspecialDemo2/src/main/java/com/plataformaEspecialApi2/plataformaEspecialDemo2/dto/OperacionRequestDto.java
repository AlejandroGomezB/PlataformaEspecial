package com.plataformaEspecialApi2.plataformaEspecialDemo2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OperacionRequestDto(
        @NotBlank
        @Pattern(
                regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$",
                message = "Solo se permiten letras"
        )
        String operacion,
        @Positive BigDecimal importe,
        @NotBlank
        @Pattern(
                regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$",
                message = "Solo se permiten letras"
        )
        String cliente,
        @NotBlank String secreto,
        String referencia
) {
}
