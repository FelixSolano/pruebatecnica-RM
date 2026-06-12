package com.example.demo.controller;

import com.example.demo.dto.EstadoUpdateRequestDto;
import com.example.demo.dto.FxOperacionRequestDto;
import com.example.demo.model.FxOperacion;
import com.example.demo.service.FxOperacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fx/operaciones")
@CrossOrigin(origins = "*")
public class FxOperacionController {

    @Autowired
    private FxOperacionService service;

    @PostMapping
    public ResponseEntity<?> registrarOperacion(@Valid @RequestBody FxOperacionRequestDto dto) {
        try {
            FxOperacion creada = service.registrarOperacion(dto);
            return new ResponseEntity<>(creada, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<FxOperacion>> listarOperaciones(@RequestParam(required = false) String estado) {
        return ResponseEntity.ok(service.listarOperaciones(estado));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(@PathVariable Long id, @Valid @RequestBody EstadoUpdateRequestDto dto) {
        try {
            FxOperacion actualizada = service.actualizarEstado(id, dto);
            return ResponseEntity.ok(actualizada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
