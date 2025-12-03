package com.gestorlab.repo;

import com.gestorlab.model.Equipo;
import java.util.List;
import java.util.Optional;

public interface IEquipoRepository {
    void save(Equipo e) throws Exception;
    Optional<Equipo> findById(String id) throws Exception;
    List<Equipo> findAll() throws Exception;
    void delete(String id) throws Exception;
}
