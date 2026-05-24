package com.proyecto.primerProy.service;

import com.proyecto.primerProy.model.Vuelo;
import com.proyecto.primerProy.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VueloService {

    @Autowired
    private VueloRepository vueloRepository;

    public List<Vuelo> findAll() {
        return vueloRepository.findAll();
    }

    public Vuelo save(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    public Vuelo findById(Long id) {
        return vueloRepository.findById(id).orElse(null);
    }

    public Vuelo update(Long id, Vuelo datos) {
        Vuelo existente = vueloRepository.findById(id).orElse(null);
        if (existente == null) return null;

        existente.setOrigen(datos.getOrigen());
        existente.setDestino(datos.getDestino());
        existente.setFechaHora(datos.getFechaHora());
        existente.setEstado(datos.getEstado());

        return vueloRepository.save(existente);
    }

    public void delete(Long id) {
        vueloRepository.deleteById(id);
    }
}