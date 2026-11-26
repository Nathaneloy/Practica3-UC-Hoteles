package es.unican.ps.ve.web;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.SecurityContext;
import lombok.Getter;
import lombok.Setter;
import es.unican.ps.ve.businessLayer.IGestionUsuariosRemote;
import es.unican.ps.ve.businessLayer.IValoracionPeliculasRemote;
import es.unican.ps.ve.entities.Pelicula;

@Named
@SessionScoped
public class UsuarioRegistradoBean implements Serializable {
	
	@Getter @Setter
	private List<Pelicula> ranking = new LinkedList<Pelicula>();
	@Getter @Setter
	private int numPeliculas;
	@Getter @Setter
	private String nombreUsuario;
	private Long idUsuario;
	
	@EJB
	private IValoracionPeliculasRemote gestionPeliculas;
	
	@EJB
	private IGestionUsuariosRemote usuarios;
	
	@Inject
	private SecurityContext ctx;
	
	@PostConstruct
	public void getUsuario() {
		nombreUsuario = ctx.getCallerPrincipal().getName();
		idUsuario = usuarios.usuarioPorNombre(nombreUsuario).getId();
	}
		
	public String doRanking() {
		System.out.println("doRanking");
		
		ranking = gestionPeliculas.rankingPersonal(idUsuario);
		numPeliculas = ranking.size();
		return "rankingUsuario.xhtml"; 
	} 

	
	
}
