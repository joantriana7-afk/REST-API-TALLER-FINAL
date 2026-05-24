package com.proyecto.primerProy.DTO;

import com.proyecto.primerProy.model.EstadoVuelo;

import java.time.LocalDateTime;

public class VueloRequestDTO {

    private String origen;
    private String destino;
    private LocalDateTime fechaHora;
    private EstadoVuelo estado;

    public VueloRequestDTO() {
    }

    public VueloRequestDTO(String origen, String destino, LocalDateTime fechaHora, EstadoVuelo estado) {
        this.origen = origen;
        this.destino = destino;
        this.fechaHora = fechaHora;
        this.estado = estado;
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