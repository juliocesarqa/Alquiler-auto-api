package com.alquiler.autos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alquiler.autos.model.Rol;
import com.alquiler.autos.service.RolService;



@RestController
@RequestMapping("/api/roles")
public class RolController {

    @Autowired
    private RolService rolService;

    
    @GetMapping
    public ResponseEntity<List<Rol>> listarRoles() {
        return ResponseEntity.ok(rolService.listarRol());
    }

    
    @GetMapping("/{idRol}")
    public ResponseEntity<Rol> obtenerRol(@PathVariable Long idRol) {
        Rol rol = rolService.obtenerRol(idRol);
        if (rol != null) {
            return ResponseEntity.ok(rol);
        }
        return ResponseEntity.notFound().build();
    }

   
    @PostMapping
    public ResponseEntity<Rol> guardarRol(@RequestBody Rol rol) {
        Rol nuevoRol = rolService.guardarRol(rol);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoRol);
    }

    
    @PutMapping("/{idRol}")
    public ResponseEntity<Rol> actualizarRol(@PathVariable Long idRol, @RequestBody Rol rol) {
        Rol actualizado = rolService.updateRol(idRol, rol);
        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        }
        return ResponseEntity.notFound().build();
    }

   
    @DeleteMapping("/{idRol}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Long idRol) {
        Rol existente = rolService.obtenerRol(idRol);
        if (existente != null) {
            rolService.eliminarRol(idRol);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}