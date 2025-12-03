package com.gestorlab.repo;

import com.gestorlab.model.Reserva;
import java.util.List;
import java.util.Optional;

public interface IReservaRepository {
    void save(Reserva r) throws Exception;
    Optional<Reserva> findById(String id) throws Exception;
    List<Reserva> findAll() throws Exception;
    List<Reserva> findByEquipoId(String equipoId) throws Exception;
    boolean isOccupied(String equipoId, java.time.LocalDateTime inicio, java.time.Duration duracion) throws Exception;
}
