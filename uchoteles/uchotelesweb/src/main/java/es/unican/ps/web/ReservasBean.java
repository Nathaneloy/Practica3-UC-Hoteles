package es.unican.ps.web;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import es.unican.ps.business.IGestionarReservas;
import es.unican.ps.business.IInformacionReservas;
import es.unican.ps.domain.DatosClientes;
import es.unican.ps.domain.DatosPago;
import es.unican.ps.domain.Habitacion;
import es.unican.ps.domain.Hotel;
import es.unican.ps.domain.Reserva;
import es.unican.ps.domain.TipoTarjeta;
import jakarta.ejb.EJB;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

public class ReservasBean {
    @EJB
	private IGestionarReservas gReservas;

    @Getter @Setter
	private Map<Habitacion, Integer> habitacionesAReservar = new HashMap<>();

    @Getter @Setter
	private Map<Habitacion, Integer> habitacionesDisponibles = new HashMap<>();

    @Getter @Setter
	private Hotel hotel;

    @Getter @Setter
	private LocalDate fechaEntrada;

	@Getter @Setter
	private LocalDate fechaSalida;

    @Getter @Setter
	private boolean noDisponibilidad = false;

    @Getter @Setter 
    private Reserva reserva;

    @Getter @Setter
    private String dni;

    @Getter @Setter
    private String nombre;

    @Getter @Setter
    private String primerApellido;

    @Getter @Setter
    private String segundoApellido;

    @Getter @Setter
    private String email;

    @Getter @Setter
    private String numTarjeta;

    private char[] cvc;

    @Getter @Setter
    private int mesCaducidad;

    @Getter @Setter
    private int anhoCaducidad;

    @Getter @Setter
    private TipoTarjeta tipo;

    @Getter @Setter
    private int idReserva;

    
    public String doReservar() {
		reserva = gReservas.bloquearReserva(hotel.getNombre(), fechaEntrada, fechaSalida, habitacionesAReservar);
        return "reservarIntroducirDatosReserva.xhtml";
	}

    public String doIniciarReserva(Hotel h) {
		hotel = h;
		return "reservarIntroducirFechas.xhtml";
	}

	public String doBuscarDisponibles() {
		habitacionesDisponibles = gReservas.consultarDisponibilidad(hotel.getNombre(), fechaEntrada, fechaSalida);
		if (!habitacionesDisponibles.isEmpty()){
            for (Habitacion h : habitacionesDisponibles.keySet()) {
                habitacionesAReservar.put(h, 0);
            }
			return "reservarHabitaciones.xhtml";
		} else {
			noDisponibilidad = true;
			return "reservarIntroducirFechas.xhtml";
		}
	}

    public String doConfirmarReserva() {
        idReserva = gReservas.confirmarReserva(reserva, 
            new DatosClientes(dni, nombre, primerApellido, segundoApellido, email), 
            new DatosPago(numTarjeta, cvc, mesCaducidad, anhoCaducidad, tipo));
        return "reservarVistaFinal.xhtml";
    }

    public String doCerrarError() {
		noDisponibilidad=false;
		return "reservarIntroducirFechas.xhtml";
	}


    public String getCvcString() {
        return (cvc != null) ? new String(cvc) : "";
    }

    public void setCvcString(String cvcString) {
        this.cvc = (cvcString != null) ? cvcString.toCharArray() : null;
    }

    public TipoTarjeta[] getTiposTarjeta() {
    return TipoTarjeta.values();
    }
    

}
