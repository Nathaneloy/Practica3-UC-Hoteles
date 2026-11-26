package es.unican.ps;

import java.util.List;

import es.unican.ps.dao.IHotelDAOLocal;
import es.unican.ps.dao.IHotelDAORemote;
import es.unican.ps.domain.Hotel;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Stateless
public class HotelDAO implements IHotelDAOLocal, IHotelDAORemote {
    @PersistenceContext(unitName="UCHotelesPU")
    private EntityManager em;

    @Override
    public List<Hotel> hoteles() {
        Query q = em.createQuery("SELECT h FROM Hotel h");
        return q.getResultList();
    }

    @Override
    public Hotel hotel(int id) {
        return em.find(Hotel.class, id); 
    }

    @Override
    public Hotel creaHotel(Hotel h) {
        em.persist(h);
        return h;
    }

    @Override
    public Hotel eliminaHotel(int id) {
        Hotel h = em.find(Hotel.class, id); 
        em.remove(h);

        return h;

    }

    @Override
    public Hotel actulizaHotel(Hotel h) {
        return em.merge(h);
    }

    @Override
    public Hotel hotelPorNombre(String nombre) {
        Query q = em.createQuery("SELECT h FROM Hotel h WHERE h.nombre = :name");
        q.setParameter("name", nombre);
        try {
            return (Hotel) q.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

}
