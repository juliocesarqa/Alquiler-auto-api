package com.alquiler.autos.service;

import com.alquiler.autos.model.Alquiler;
import com.alquiler.autos.model.Auto;
import com.alquiler.autos.repository.AlquilerRepository;
import com.alquiler.autos.repository.AutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlquilerService {

    @Autowired
    private AlquilerRepository alquilerRepository;

    @Autowired
    private AutoRepository autoRepository;

    public List<Alquiler> listarTodos() {
        return alquilerRepository.findAll();
    }

    public List<Alquiler> listarPorAuto(Long autoId) {
        return alquilerRepository.findByAutoId(autoId);
    }

    public Alquiler crearAlquiler(Long autoId, Alquiler alquiler) {
        Auto auto = autoRepository.findById(autoId)
                .orElseThrow(() -> new RuntimeException("Auto no encontrado"));

        if (!auto.isDisponibilidad()) {
            throw new RuntimeException("El auto no está disponible");
        }

        if (alquiler.getFechaInicio() == null || alquiler.getFechaFin() == null
                || !alquiler.getFechaInicio().isBefore(alquiler.getFechaFin())) {
            throw new RuntimeException("Rango de horario inválido");
        }

        List<Alquiler> choques = alquilerRepository.buscarSolapamientos(
                autoId, alquiler.getFechaInicio(), alquiler.getFechaFin()
        );

        if (!choques.isEmpty()) {
            throw new IllegalStateException("El horario seleccionado ya está ocupado");
        }

        alquiler.setAuto(auto);
        return alquilerRepository.save(alquiler);
    }

    public void eliminar(Long id) {
        alquilerRepository.deleteById(id);
    }
}