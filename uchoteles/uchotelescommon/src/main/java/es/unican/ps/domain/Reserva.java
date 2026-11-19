package es.unican.ps.domain;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@SuppressWarnings("serial")
@NoArgsConstructor 
@Entity
@Table(name = "Reservas")
public class Reserva implements Serializable {
    @Id 
    @GeneratedValue 
    private int id;
    @Column(name ="fechEntr", nullable = false)
    private LocalDate fechaEntrada;
    @Column(name ="fechSali", nullable = false)
    private LocalDate fechaSalida;
    @Column(name ="bloquead", nullable = false)
    private Boolean bloqueada;
    @OneToOne 
    @JoinColumn(name ="DatosPago_FK")
    private DatosPago datos;
    @OneToOne 
    @JoinColumn(name ="DatosClientes_FK")
    private DatosClientes clientes;
    @OneToMany 
    @JoinColumn(name="Reserva_FK")
    private List<ReservaTipoHabitacion> lineasReservas;

    

    public Reserva(int id, LocalDate fechaEntrada, LocalDate fechaSalida, Boolean bloqueada, DatosPago datos,
            DatosClientes clientes) {
        this.id = id;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.bloqueada = bloqueada;
        this.datos = datos;
        this.clientes = clientes;
        lineasReservas = new ArrayList<>();
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }
    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }
    public LocalDate getFechaSalida() {
        return fechaSalida;
    }
    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    public Boolean getBloqueada() {
        return bloqueada;
    }
    public void setBloqueada(Boolean bloqueada) {
        this.bloqueada = bloqueada;
    }
    public Double getImporte() {
        Double importe = 0d;
        for (ReservaTipoHabitacion r : lineasReservas) {
            importe += r.getPrecioPorNoche();
        }
        return importe;
    }
    public DatosPago getDatos() {
        return datos;
    }
    public void setDatos(DatosPago datos) {
        this.datos = datos;
    }
    public DatosClientes getClientes() {
        return clientes;
    }
    public void setClientes(DatosClientes clientes) {
        this.clientes = clientes;
    }
    public List<ReservaTipoHabitacion> getLineasReservas() {
        return lineasReservas;
    }
    public void setLineasReservas(List<ReservaTipoHabitacion> lineasReservas) {
        this.lineasReservas = lineasReservas;
    }

    
}
