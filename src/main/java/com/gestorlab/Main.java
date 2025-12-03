package com.gestorlab;

import com.gestorlab.event.EventBus;
import com.gestorlab.model.Equipo;
import com.gestorlab.model.Reserva;
import com.gestorlab.repo.IEquipoRepository;
import com.gestorlab.repo.IReservaRepository;
import com.gestorlab.repo.impl.EquipoRepositoryH2;
import com.gestorlab.repo.impl.ReservaRepositoryH2;
import com.gestorlab.service.EquipoService;
import com.gestorlab.service.ReservaService;

import javax.swing.*;
import java.awt.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                IEquipoRepository repoE = new EquipoRepositoryH2();
                IReservaRepository repoR = new ReservaRepositoryH2();
                EquipoService equipoService = new EquipoService(repoE);
                ReservaService reservaService = new ReservaService(repoR);

                JFrame frame = new JFrame("Gestor de Laboratorio - NetBeans");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(700,500);
                frame.setLayout(new BorderLayout());

                DefaultListModel<String> listModel = new DefaultListModel<>();
                JList<String> list = new JList<>(listModel);
                frame.add(new JScrollPane(list), BorderLayout.CENTER);

                JPanel controls = new JPanel();
                JButton btnLoad = new JButton("Cargar equipos");
                JButton btnAdd = new JButton("Agregar equipo demo");
                JButton btnReserve = new JButton("Crear reserva demo");
                controls.add(btnLoad); controls.add(btnAdd); controls.add(btnReserve);
                frame.add(controls, BorderLayout.SOUTH);

                btnLoad.addActionListener(ev -> {
                    try {
                        listModel.clear();
                        for (Equipo e : equipoService.listar()) listModel.addElement(e.toString());
                    } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(frame, ex.getMessage()); }
                });

                btnAdd.addActionListener(ev -> {
                    try {
                        String id = JOptionPane.showInputDialog(frame, "ID (ej: E10)", "E" + (System.currentTimeMillis()%1000));
                        if (id == null) return;
                        Equipo e = new Equipo.Builder().id(id).nombre("Equipo " + id).categoria("General").build();
                        equipoService.crearEquipo(e);
                        btnLoad.doClick();
                    } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(frame, ex.getMessage()); }
                });

                btnReserve.addActionListener(ev -> {
                    try {
                        String equipoId = JOptionPane.showInputDialog(frame, "Ingrese ID de equipo a reservar (ej: E01)", "E01");
                        if (equipoId == null) return;
                        LocalDateTime inicio = LocalDateTime.now().plusMinutes(1);
                        Duration dur = Duration.ofMinutes(30);
                        Reserva r = new Reserva(UUID.randomUUID().toString(), equipoId, inicio, dur, "Reserva demo");
                        var res = reservaService.reservar(r);
                        JOptionPane.showMessageDialog(frame, res.isSuccess() ? "Reserva creada" : "Error: " + res.getMessage());
                    } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(frame, ex.getMessage()); }
                });

                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });
    }
}
