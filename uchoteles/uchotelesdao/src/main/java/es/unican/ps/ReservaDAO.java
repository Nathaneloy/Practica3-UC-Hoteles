package es.unican.ps;

import java.util.List;

import es.unican.ps.dao.IReservaDAOLocal;
import es.unican.ps.dao.IReservaDAORemote;
import es.unican.ps.domain.Reserva;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Stateless
public class ReservaDAO implements IReservaDAOLocal, IReservaDAORemote {
    @PersistenceContext(unitName="UCHotelesPU")
    private EntityManager em;

    @Override
    public List<Reserva> reservas() {
        Query q = em.createQuery("SELECT r FROM Reserva r");
        return q.getResultList();
    }

    @Override
    public Reserva reserva(int id) {
        return em.find(Reserva.class, id); 
    }

    @Override
    public Reserva creaReserva(Reserva r) {
        em.persist(r);
        return r;
    }

    @Override
    public Reserva eliminaReserva(int id) {
        Reserva r = em.find(Reserva.class, id); 
        em.remove(r);

        return r;
    }

    @Override
    public Reserva actulizaReserva(Reserva r) {
        return em.merge(r);
    }

}
