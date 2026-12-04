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
        if (!habitacion.matches("^[123][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }
        if (!cliente.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}$") || cliente.replace(" ", "").length() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }
       repository.guardar(habitacion, cliente, fechaReserva);
        return "Reserva registrada con exito";
    }
}