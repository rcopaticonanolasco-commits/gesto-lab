package com.gestorlab;

import com.gestorlab.model.Reserva;
import com.gestorlab.repo.IReservaRepository;
import com.gestorlab.service.ReservaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ReservaServiceTest {

    IReservaRepository repo = Mockito.mock(IReservaRepository.class);
    ReservaService service;

    @BeforeEach
    void setup(){
        service = new ReservaService(repo);
    }

    @Test
    void reservar_equipo_ocupado() throws Exception {
        LocalDateTime inicio = LocalDateTime.now();
        when(repo.isOccupied("E01", inicio, Duration.ofMinutes(30))).thenReturn(true);
        Reserva r = new Reserva("R1","E01", inicio, Duration.ofMinutes(30), "test");
        var res = service.reservar(r);
        assertFalse(res.isSuccess());
    }

    @Test
    void reservar_equipo_libre() throws Exception {
        LocalDateTime inicio = LocalDateTime.now();
        when(repo.isOccupied("E01", inicio, Duration.ofMinutes(30))).thenReturn(false);
        Reserva r = new Reserva("R2","E01", inicio, Duration.ofMinutes(30), "test");
        var res = service.reservar(r);
        assertTrue(res.isSuccess());
        verify(repo, times(1)).save(r);
    }
}
