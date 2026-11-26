package es.unican.ps.ve.web;

import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.transaction.SystemException;
import jakarta.transaction.UserTransaction;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

import es.unican.ps.ve.businessLayer.*;
import es.unican.ps.ve.entities.Artista;
import es.unican.ps.ve.entities.Pelicula;


@SuppressWarnings("serial")
@Named
@RequestScoped
public class BusquedasBean implements Serializable {
	
	@EJB
	private IConsultasPeliculasLocal ve;
	
	@Getter @Setter
	private String nombre;
	@Getter @Setter
	private Pelicula pelicula;
	@Getter @Setter
	private Artista artista;
	@Getter @Setter
	private boolean noEncontrado = false;
	
	public BusquedasBean() {
		System.out.println("BusquedasBean creado");
	}

	public String doBuscaActor() {
		List<Artista> artistas =ve.artista(nombre);
		if (artistas.size()>0) {
			// REstriccion de esta version, suponemos que solo hay un artista
			artista = artistas.get(0);
			return "artista.xhtml";
		} else {
			noEncontrado=true;
			return "ve.xhtml";
		}
	}
	
	public String doBuscaPelicula() {
		List<Pelicula> peliculas =ve.pelicula(nombre);
		if (peliculas.size()>0) {
			/// Restriccion de esta version, suponemos que solo hay una pelicula
			pelicula = peliculas.get(0);
			return "pelicula.xhtml";
		} else {
			noEncontrado=true;
			return "ve.xhtml";
		}
	}

	public String doCerrarError() {
		noEncontrado=false;
		return "ve.xhtml";
	}

}
