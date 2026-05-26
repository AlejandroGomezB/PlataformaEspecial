package com.plataformaEspecial.plataformaEspecialDemo.dto;

import jakarta.validation.constraints.NotBlank;

public record UserDtoRequest(
        @NotBlank String name,
        @NotBlank String password
) {
}
