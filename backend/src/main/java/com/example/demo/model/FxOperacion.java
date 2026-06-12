package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "fx_operacion")
public class FxOperacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "moneda_origen", nullable = false, length = 3)
    private String monedaOrigen;

    @Column(name = "moneda_destino", nullable = false, length = 3)
    private String monedaDestino;

    @Column(name = "monto_origen", nullable = false, precision = 18, scale = 4)
    private BigDecimal montoOrigen;

    @Column(name = "tipo_cambio", nullable = false, precision = 10, scale = 6)
    private BigDecimal tipoCambio;

    @Column(name = "monto_destino", insertable = false, updatable = false)
    private BigDecimal montoDestino;

    @Column(name = "fecha_operacion", insertable = false)
    private LocalDate fechaOperacion;

    @Column(name = "estado")
    private String estado;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (this.estado == null) {
            this.estado = "PENDIENTE";
        }
    }
}
