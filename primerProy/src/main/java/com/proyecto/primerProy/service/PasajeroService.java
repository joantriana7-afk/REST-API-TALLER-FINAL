package com.proyecto.primerProy.service;

import com.proyecto.primerProy.model.Pasajero;
import com.proyecto.primerProy.repository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasajeroService {

    @Autowired
    private PasajeroRepository pasajeroRepository;

    public List<Pasajero> findAll() {
        return pasajeroRepository.findAll();
    }

    public Pasajero save(Pasajero pasajero) {
        return pasajeroRepository.save(pasajero);
    }

    public Pasajero findById(Long id) {
        return pasajeroRepository.findById(id).orElse(null);
    }

    public Pasajero update(Long id, Pasajero datos) {
        Pasajero existente = pasajeroRepository.findById(id).orElse(null);
        if (existente == null) return null;

        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setDocumento(datos.getDocumento());
        existente.setEmail(datos.getEmail());

        return pasajeroRepository.save(existente);
    }

    public void delete(Long id) {
        pasajeroRepository.deleteById(id);
    }
}