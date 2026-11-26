package es.unican.ps.business;

import java.time.LocalDate;
import java.util.Map;

import es.unican.ps.domain.DatosClientes;
import es.unican.ps.domain.DatosPago;
import es.unican.ps.domain.Habitacion;
import es.unican.ps.domain.Reserva;

public interface IGestionarReservas {

    public Map<Habitacion, Integer> consultarDisponibilidad(String nombreHotel, LocalDate fechaEntrada, LocalDate fechaSalida);

    public Reserva bloquearReserva(String nombreHotel, LocalDate fechaEntrada, LocalDate fechaSalida, Map<Habitacion, Integer> cantidadHabitaciones);

    public int confirmarReserva(Reserva reserva, DatosClientes cliente, DatosPago pago);

    public Reserva cancelarReserva(int idReserva);
    

}
