package com.alquiler.autos.controller;

import com.alquiler.autos.model.Auto;
import com.alquiler.autos.service.AutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autos")
public class AutoController {

    @Autowired
    private AutoService autoService;

    @GetMapping
    public List<Auto> listarAutos() {
        return autoService.listarTodos();
    }

    @PostMapping
    public Auto crearAuto(@RequestBody Auto auto) {
        return autoService.guardar(auto);
    }

    @GetMapping("/{id}")
    public Auto obtenerAuto(@PathVariable Long id) {
        return autoService.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarAuto(@PathVariable Long id) {
        autoService.eliminar(id);
    }
}