package com.hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public String registrarReserva(String habitacion, String cliente, LocalDate fechaReserva) {
        if (habitacion == null || habitacion.isBlank() || cliente == null || cliente.isBlank() || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        return null;
    }
}