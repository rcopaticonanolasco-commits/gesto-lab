package com.gestorlab.repo.impl;

import com.gestorlab.model.Reserva;
import com.gestorlab.repo.IReservaRepository;
import com.gestorlab.util.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReservaRepositoryH2 implements IReservaRepository {

    @Override
    public void save(Reserva r) throws Exception {
        try (Connection c = DB.getConnection()) {
            PreparedStatement p = c.prepareStatement(
                "MERGE INTO reservas (id,equipo_id,inicio,duracion_minutes,descripcion) KEY(id) VALUES (?,?,?,?,?)"
            );
            p.setString(1, r.getId());
            p.setString(2, r.getEquipoId());
            p.setObject(3, r.getInicio());
            p.setInt(4, (int) r.getDuracion().toMinutes());
            p.setString(5, r.getDescripcion());
            p.executeUpdate();
        }
    }

    @Override
    public Optional<Reserva> findById(String id) throws Exception {
        try (Connection c = DB.getConnection()) {
            PreparedStatement p = c.prepareStatement("SELECT id,equipo_id,inicio,duracion_minutes,descripcion FROM reservas WHERE id = ?");
            p.setString(1,id);
            ResultSet rs = p.executeQuery();
            if (rs.next()) {
                Reserva r = new Reserva(rs.getString(1), rs.getString(2), rs.getTimestamp(3).toLocalDateTime(), Duration.ofMinutes(rs.getInt(4)), rs.getString(5));
                return Optional.of(r);
            }
            return Optional.empty();
        }
    }

    @Override
    public List<Reserva> findAll() throws Exception {
        try (Connection c = DB.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery("SELECT id,equipo_id,inicio,duracion_minutes,descripcion FROM reservas");
            List<Reserva> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Reserva(rs.getString(1), rs.getString(2), rs.getTimestamp(3).toLocalDateTime(), Duration.ofMinutes(rs.getInt(4)), rs.getString(5)));
            }
            return list;
        }
    }

    @Override
    public List<Reserva> findByEquipoId(String equipoId) throws Exception {
        try (Connection c = DB.getConnection()) {
            PreparedStatement p = c.prepareStatement("SELECT id,equipo_id,inicio,duracion_minutes,descripcion FROM reservas WHERE equipo_id = ?");
            p.setString(1,equipoId);
            ResultSet rs = p.executeQuery();
            List<Reserva> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Reserva(rs.getString(1), rs.getString(2), rs.getTimestamp(3).toLocalDateTime(), Duration.ofMinutes(rs.getInt(4)), rs.getString(5)));
            }
            return list;
        }
    }

    @Override
    public boolean isOccupied(String equipoId, LocalDateTime inicio, Duration duracion) throws Exception {
        try (Connection c = DB.getConnection()) {
            PreparedStatement p = c.prepareStatement("SELECT inicio,duracion_minutes FROM reservas WHERE equipo_id = ?");
            p.setString(1,equipoId);
            ResultSet rs = p.executeQuery();
            while (rs.next()) {
                LocalDateTime otherInicio = rs.getTimestamp(1).toLocalDateTime();
                LocalDateTime otherFin = otherInicio.plusMinutes(rs.getInt(2));
                LocalDateTime fin = inicio.plus(duracion);
                if (inicio.isBefore(otherFin) && fin.isAfter(otherInicio)) return true;
            }
            return false;
        }
    }
}
