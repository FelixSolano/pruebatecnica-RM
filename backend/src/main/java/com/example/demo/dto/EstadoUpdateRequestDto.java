package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class EstadoUpdateRequestDto {
    @NotBlank
    @Pattern(regexp = "^(PENDIENTE|EJECUTADA|ANULADA)$")
    private String estado;
}
