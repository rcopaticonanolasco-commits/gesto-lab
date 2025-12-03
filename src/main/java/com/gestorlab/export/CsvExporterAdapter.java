package com.gestorlab.export;

import com.gestorlab.model.Equipo;

import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.BufferedWriter;
import java.util.List;

public class CsvExporterAdapter {
    public void export(List<Equipo> equipos, OutputStream out) throws Exception {
        try(BufferedWriter w = new BufferedWriter(new OutputStreamWriter(out))) {
            w.write("id,nombre,categoria\n");
            for (Equipo e : equipos) {
                w.write(String.format("%s,%s,%s\n", e.getId(), e.getNombre(), e.getCategoria()));
            }
            w.flush();
        }
    }
}
