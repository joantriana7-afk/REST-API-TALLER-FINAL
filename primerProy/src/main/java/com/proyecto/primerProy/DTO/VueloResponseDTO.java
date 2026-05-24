package com.proyecto.primerProy.DTO;

import com.proyecto.primerProy.model.EstadoVuelo;
import com.proyecto.primerProy.model.Vuelo;

import java.time.LocalDateTime;

public class VueloResponseDTO {

    private Long id;
    private String origen;
    private String destino;
    private LocalDateTime fechaHora;
    private EstadoVuelo estado;

    public VueloResponseDTO() {
    }

    public VueloResponseDTO(Long id, String origen, String destino, LocalDateTime fechaHora, EstadoVuelo estado) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    public static VueloResponseDTO desde(Vuelo vuelo) {
        return new VueloResponseDTO(
                vuelo.getId(),
                vuelo.getOrigen(),
                vuelo.getDestino(),
                vuelo.getFechaHora(),
                vuelo.getEstado()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public EstadoVuelo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVuelo estado) {
        this.estado = estado;
    }
}