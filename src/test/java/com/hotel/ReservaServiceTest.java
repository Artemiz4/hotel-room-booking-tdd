package com.hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservaServiceTest {

    private ReservaRepository repository;
    private ReservaService service;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(ReservaRepository.class);
        service = new ReservaService(repository);
    }

    @Test
    void testCamposEnBlanco() {
        String resultado = service.registrarReserva("", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void testHabitacionInvalida() {
        String resultado = service.registrarReserva("405", "Carlos", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void testNombreClienteCorto() {
        String resultado = service.registrarReserva("101", "Ana", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }
    @Test
    void testFechaInvalida() {
        String resultado = service.registrarReserva("101", "Carlos", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado );
    }
    @Test
    void testReservaExitosa() {
        LocalDate fechaFutura = LocalDate.now().plusDays(2);
        String resultado = service.registrarReserva("101", "Carlos", fechaFutura);

        assertEquals("Reserva registrada con exito", resultado);
        Mockito.verify(repository).guardar("101", "Carlos", fechaFutura);
    }
}