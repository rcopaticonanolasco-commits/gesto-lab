package com.gestorlab.repo.impl;

import com.gestorlab.model.Equipo;
import com.gestorlab.repo.IEquipoRepository;
import com.gestorlab.util.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EquipoRepositoryH2 implements IEquipoRepository {

    @Override
    public void save(Equipo e) throws Exception {
        try (Connection c = DB.getConnection()) {
            // upsert
            PreparedStatement p = c.prepareStatement(
                "MERGE INTO equipos (id,nombre,categoria) KEY(id) VALUES (?,?,?)"
            );
            p.setString(1, e.getId());
            p.setString(2, e.getNombre());
            p.setString(3, e.getCategoria());
            p.executeUpdate();
        }
    }

    @Override
    public Optional<Equipo> findById(String id) throws Exception {
        try (Connection c = DB.getConnection()) {
            PreparedStatement p = c.prepareStatement("SELECT id,nombre,categoria FROM equipos WHERE id = ?");
            p.setString(1,id);
            ResultSet rs = p.executeQuery();
            if (rs.next()) {
                Equipo e = new Equipo.Builder().id(rs.getString(1)).nombre(rs.getString(2)).categoria(rs.getString(3)).build();
                return Optional.of(e);
            }
            return Optional.empty();
        }
    }

    @Override
    public List<Equipo> findAll() throws Exception {
        try (Connection c = DB.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery("SELECT id,nombre,categoria FROM equipos");
            List<Equipo> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Equipo.Builder().id(rs.getString(1)).nombre(rs.getString(2)).categoria(rs.getString(3)).build());
            }
            return list;
        }
    }

    @Override
    public void delete(String id) throws Exception {
        try (Connection c = DB.getConnection()) {
            PreparedStatement p = c.prepareStatement("DELETE FROM equipos WHERE id = ?");
            p.setString(1,id);
            p.executeUpdate();
        }
    }
}
