package es.unican.ps.exceptions;

import es.unican.ps.domain.TipoHabitacion;

public class HabitacionDeTipoXNoDisponible extends RuntimeException {
    TipoHabitacion tipo;

    public HabitacionDeTipoXNoDisponible(TipoHabitacion tipo) {
        this.tipo = tipo;
    }
    
}
