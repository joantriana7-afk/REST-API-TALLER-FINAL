package com.proyecto.primerProy.service;

import com.proyecto.primerProy.DTO.ReservaRequestDTO;
import com.proyecto.primerProy.DTO.ReservaResponseDTO;
import com.proyecto.primerProy.model.Pasajero;
import com.proyecto.primerProy.model.Reserva;
import com.proyecto.primerProy.model.Vuelo;
import com.proyecto.primerProy.repository.PasajeroRepository;
import com.proyecto.primerProy.repository.ReservaRepository;
import com.proyecto.primerProy.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository,
                          PasajeroRepository pasajeroRepository,
                          VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public List<ReservaResponseDTO> findAll() {
        return reservaRepository.findAll()
                .stream()
                .map(ReservaResponseDTO::desdeReserva)
                .collect(Collectors.toList());
    }

    public ReservaResponseDTO findById(Long id) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null) return null;
        return ReservaResponseDTO.desdeReserva(reserva);
    }

    public ReservaResponseDTO save(ReservaRequestDTO dto) {
        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);

        if (pasajero == null || vuelo == null) return null;

        Reserva reserva = new Reserva(
                dto.getFechaReserva(),
                dto.getClase(),
                pasajero,
                vuelo
        );

        Reserva guardada = reservaRepository.save(reserva);
        return ReservaResponseDTO.desdeReserva(guardada);
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto) {
        Reserva existente = reservaRepository.findById(id).orElse(null);
        if (existente == null) return null;

        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);

        if (pasajero == null || vuelo == null) return null;

        existente.setFechaReserva(dto.getFechaReserva());
        existente.setClase(dto.getClase());
        existente.setPasajero(pasajero);
        existente.setVuelo(vuelo);

        Reserva actualizada = reservaRepository.save(existente);
        return ReservaResponseDTO.desdeReserva(actualizada);
    }

    public void delete(Long id) {
        reservaRepository.deleteById(id);
    }
}