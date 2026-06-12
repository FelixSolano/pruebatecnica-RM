package com.example.demo.service;

import com.example.demo.dto.EstadoUpdateRequestDto;
import com.example.demo.dto.FxOperacionRequestDto;
import com.example.demo.model.FxOperacion;
import com.example.demo.repository.FxOperacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FxOperacionService {

    @Autowired
    private FxOperacionRepository repository;

    @Transactional
    public FxOperacion registrarOperacion(FxOperacionRequestDto dto) {
        if (dto.getMonedaOrigen().equalsIgnoreCase(dto.getMonedaDestino())) {
            throw new IllegalArgumentException("La moneda de origen y destino deben ser distintas");
        }

        FxOperacion operacion = new FxOperacion();
        operacion.setMonedaOrigen(dto.getMonedaOrigen().toUpperCase());
        operacion.setMonedaDestino(dto.getMonedaDestino().toUpperCase());
        operacion.setMontoOrigen(dto.getMontoOrigen());
        operacion.setTipoCambio(dto.getTipoCambio());
        
        return repository.save(operacion);
    }

    public List<FxOperacion> listarOperaciones(String estado) {
        if (estado != null && !estado.isEmpty()) {
            return repository.findByEstado(estado.toUpperCase());
        }
        return repository.findAll();
    }

    @Transactional
    public FxOperacion actualizarEstado(Long id, EstadoUpdateRequestDto dto) {
        FxOperacion operacion = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Operacion no encontrada"));

        if ("ANULADA".equalsIgnoreCase(operacion.getEstado())) {
            throw new IllegalArgumentException("No se puede modificar una operacion ANULADA");
        }

        operacion.setEstado(dto.getEstado().toUpperCase());
        return repository.save(operacion);
    }
}
