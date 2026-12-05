package com.alquiler.autos.service;

import com.alquiler.autos.model.Auto;
import com.alquiler.autos.repository.AutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutoService {

    @Autowired
    private AutoRepository autoRepository;

    public List<Auto> listarTodos() {
        return autoRepository.findAll();
    }

    public List<Auto> listarDisponibles() {
        return autoRepository.findByDisponibilidadTrue();
    }

    public Auto guardar(Auto auto) {
        return autoRepository.save(auto);
    }

    public Auto obtenerPorId(Long id) {
        return autoRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        autoRepository.deleteById(id);
    }
}