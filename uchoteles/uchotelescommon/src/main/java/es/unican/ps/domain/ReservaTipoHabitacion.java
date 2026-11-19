package es.unican.ps.domain;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@SuppressWarnings("serial")
@NoArgsConstructor 
@Entity
@Table(name = "ReservaTipoHabitaciones")
public class ReservaTipoHabitacion implements Serializable {
    @Id 
    @GeneratedValue 
    private int id;
    @Column(name ="numHabit", nullable = false)
    private int numHabitaciones;
    @Column(name ="precNoch", nullable = false)
    private double precioPorNoche;
    @OneToOne 
    @JoinColumn(name ="Habitacion_FK", nullable = false)
    private Habitacion habitacion;

    

    public ReservaTipoHabitacion(int numHabitaciones, double precioPorNoche, Habitacion habitacion) {
        this.numHabitaciones = numHabitaciones;
        this.precioPorNoche = precioPorNoche;
        this.habitacion = habitacion;
    }

    public int getNumHabitaciones() {
        return numHabitaciones;
    }
    public void setNumHabitaciones(int numHabitaciones) {
        this.numHabitaciones = numHabitaciones;
    }
    public double getPrecioPorNoche() {
        return precioPorNoche;
    }
    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }
    public Habitacion getHabitacion() {
        return habitacion;
    }
    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    
}
