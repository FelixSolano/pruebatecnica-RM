package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FxOperacionRequestDto {

    @NotBlank
    private String monedaOrigen;

    @NotBlank
    private String monedaDestino;

    @NotNull
    @Positive
    private BigDecimal montoOrigen;

    @NotNull
    @Positive
    private BigDecimal tipoCambio;
}
