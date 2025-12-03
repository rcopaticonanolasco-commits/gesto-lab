package com.gestorlab.model;

public class Equipo {
    private final String id;
    private String nombre;
    private String categoria;

    private Equipo(Builder b){
        this.id = b.id;
        this.nombre = b.nombre;
        this.categoria = b.categoria;
    }

    public String getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getCategoria(){ return categoria; }

    public static class Builder{
        private String id;
        private String nombre;
        private String categoria;
        public Builder id(String id){ this.id=id; return this; }
        public Builder nombre(String n){ this.nombre=n; return this; }
        public Builder categoria(String c){ this.categoria=c; return this; }
        public Equipo build(){ return new Equipo(this); }
    }

    @Override
    public String toString(){ return id + " - " + nombre + " (" + categoria + ")"; }
}
