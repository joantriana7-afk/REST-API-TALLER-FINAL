package com.proyecto.primerProy.DTO;

import com.proyecto.primerProy.model.Pasajero;

public class PasajeroResponseDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String documento;
    private String email;

    public PasajeroResponseDTO() {
    }

    public PasajeroResponseDTO(Long id, String nombre, String apellido, String documento, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.email = email;
    }

    public static PasajeroResponseDTO desde(Pasajero pasajero) {
        return new PasajeroResponseDTO(
                pasajero.getId(),
                pasajero.getNombre(),
                pasajero.getApellido(),
                pasajero.getDocumento(),
                pasajero.getEmail()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}