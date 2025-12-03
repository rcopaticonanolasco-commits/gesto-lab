package com.gestorlab.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Reserva {
    private final String id;
    private final String equipoId;
    private final LocalDateTime inicio;
    private final Duration duracion;
    private final String descripcion;

    public Reserva(String id, String equipoId, LocalDateTime inicio, Duration duracion, String descripcion){
        this.id = id;
        this.equipoId = equipoId;
        this.inicio = inicio;
        this.duracion = duracion;
        this.descripcion = descripcion;
    }

    public String getId(){ return id; }
    public String getEquipoId(){ return equipoId; }
    public LocalDateTime getInicio(){ return inicio; }
    public Duration getDuracion(){ return duracion; }
    public String getDescripcion(){ return descripcion; }
}
