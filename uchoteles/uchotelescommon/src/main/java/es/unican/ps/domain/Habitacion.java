package es.unican.ps.domain;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@SuppressWarnings("serial")
@NoArgsConstructor 
@Entity
@Table(name = "Habitaciones")
public class Habitacion implements Serializable {
    @Id 
    @GeneratedValue 
    private int id;
    @Column(name ="disponib",nullable = false)
    private int disponibles;
    @Column(name ="preciNoc", nullable = false)
    private double precioPorNoche;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoHabitacion tipo;

    

    public Habitacion(int disponibles, double precioPorNoche, TipoHabitacion tipo) {
        this.disponibles = disponibles;
        this.precioPorNoche = precioPorNoche;
        this.tipo = tipo;
    }

    public int getDisponibles() {
        return disponibles;
    }
    public void setDisponibles(int disponibles) {
        this.disponibles = disponibles;
    }
    public double getPrecioPorNoche() {
        return precioPorNoche;
    }
    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }
    public TipoHabitacion getTipo() {
        return tipo;
    }
    public void setTipo(TipoHabitacion tipo) {
        this.tipo = tipo;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + disponibles;
        long temp;
        temp = Double.doubleToLongBits(precioPorNoche);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((tipo == null) ? 0 : tipo.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Habitacion other = (Habitacion) obj;
        if (disponibles != other.disponibles)
            return false;
        if (Double.doubleToLongBits(precioPorNoche) != Double.doubleToLongBits(other.precioPorNoche))
            return false;
        if (tipo != other.tipo)
            return false;
        return true;
    }

    

}
