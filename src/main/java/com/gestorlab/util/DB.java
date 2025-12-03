package com.gestorlab.util;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;



public class DB {
    private static final String URL = "jdbc:h2:./data/gestorlab;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASS = "";

    static {
        try {
            runSeed();
        } catch (Exception e) {
            System.err.println("Error ejecutando seed SQL:");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private static void runSeed() throws Exception {
        try (Connection c = getConnection();
             Statement s = c.createStatement()) {

            InputStream in = DB.class.getResourceAsStream("/seed.sql");
            if (in == null) {
                System.out.println("No se encontró el archivo seed.sql en resources");
                return;
            }

            String sql = new Scanner(in, StandardCharsets.UTF_8).useDelimiter("\\A").next();
            for (String stmt : sql.split(";")) {
                String t = stmt.trim();
                if (!t.isEmpty()) {
                    s.execute(t);
                }
            }
            System.out.println("Seed SQL ejecutado correctamente");
        }
    }
}

