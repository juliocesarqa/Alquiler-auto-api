package com.alquiler.autos.controller;

import com.alquiler.autos.model.Alquiler;
import com.alquiler.autos.service.AlquilerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/alquileres")
public class AlquilerController {

    @Autowired
    private AlquilerService alquilerService;

    @GetMapping
    public List<Alquiler> listarAlquileres() {
        return alquilerService.listarTodos();
    }

    @GetMapping("/auto/{autoId}")
    public List<Alquiler> listarPorAuto(@PathVariable Long autoId) {
        return alquilerService.listarPorAuto(autoId);
    }

    @PostMapping("/auto/{autoId}")
    public ResponseEntity<?> crearAlquiler(@PathVariable Long autoId, @RequestBody Alquiler alquiler) {
        try {
            Alquiler guardado = alquilerService.crearAlquiler(autoId, alquiler);
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public void eliminarAlquiler(@PathVariable Long id) {
        alquilerService.eliminar(id);
    }
}