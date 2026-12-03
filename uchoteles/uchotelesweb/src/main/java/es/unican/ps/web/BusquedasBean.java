package es.unican.ps.web;

import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.transaction.SystemException;
import jakarta.transaction.UserTransaction;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import es.unican.ps.business.IGestionarReservas;
import es.unican.ps.business.IInformacionReservas;
import es.unican.ps.domain.*;


@SuppressWarnings("serial")
@Named
@RequestScoped
public class BusquedasBean implements Serializable {
	
	@EJB
	private IInformacionReservas iReservas;
	
	@Getter @Setter
	private String nombre;

	@Getter @Setter
	private String localidad;

	@Getter @Setter
	private Map<Habitacion, Integer> habitacionesAReservar = new HashMap<>();

	@Getter @Setter
	private List<Hotel> hoteles;

	@Getter @Setter
	private boolean noEncontrado = false;

	
	public BusquedasBean() {
		System.out.println("BusquedasBean creado");
	}


	public String doBuscarPorNombre() {
		Hotel h = iReservas.buscarHotelPorNombre(nombre);
		if (h != null) {
			hoteles = new ArrayList<>();
			hoteles.add(h);
			return "hoteles.xhtml";
		} else {
			noEncontrado=true;
			return "vistaBuscarHoteles.xhtml";
		}
	}

	public String doBuscarPorLocalidad() {
		hoteles = iReservas.buscarHotelPorLocalidad(localidad);
		if (!hoteles.isEmpty()) {
			return "hoteles.xhtml";
		} else {
			noEncontrado=true;
			return "vistaBuscarHoteles.xhtml";
		}
	}

	public String doCerrarError() {
		noEncontrado=false;
		return "vistaBuscarHoteles.xhtml";
	}



}
