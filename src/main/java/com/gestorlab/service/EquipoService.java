package com.gestorlab.service;

import com.gestorlab.model.Equipo;
import com.gestorlab.repo.IEquipoRepository;

import java.util.List;
import java.util.Optional;

public class EquipoService {
    private final IEquipoRepository repo;

    public EquipoService(IEquipoRepository repo){
        this.repo = repo;
    }

    public void crearEquipo(Equipo e) throws Exception { repo.save(e); }
    public Optional<Equipo> obtener(String id) throws Exception { return repo.findById(id); }
    public List<Equipo> listar() throws Exception { return repo.findAll(); }
    public void eliminar(String id) throws Exception { repo.delete(id); }
}
