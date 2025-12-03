package com.gestorlab.service;

import com.gestorlab.model.Reserva;
import com.gestorlab.repo.IReservaRepository;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ReservaService {
    private final IReservaRepository repo;

    public ReservaService(IReservaRepository repo){
        this.repo = repo;
    }

    public Result reservar(Reserva r) throws Exception {
        if (repo.isOccupied(r.getEquipoId(), r.getInicio(), r.getDuracion())) {
            return Result.failure("Equipo ocupado en ese periodo");
        }
        repo.save(r);
        return Result.success();
    }

    public Optional<Reserva> obtener(String id) throws Exception { return repo.findById(id); }
    public List<Reserva> listar() throws Exception { return repo.findAll(); }

    public static class Result {
        private final boolean ok;
        private final String message;
        private Result(boolean ok, String message){ this.ok=ok; this.message=message; }
        public static Result success(){ return new Result(true, "ok"); }
        public static Result failure(String m){ return new Result(false,m); }
        public boolean isSuccess(){ return ok; }
        public String getMessage(){ return message; }
    }
}
