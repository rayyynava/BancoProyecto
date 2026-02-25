package service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import modelo.Registro;

@Stateless
public class RegistroService {

    @PersistenceContext(unitName = "miPU")
    private EntityManager em;

    public void crear(Registro r) {
        em.persist(r);
    }

    public List<Registro> listar() {
        return em.createQuery("SELECT r FROM Registro r", Registro.class).getResultList();
    }

    public void eliminar(Long id) {
        Registro r = em.find(Registro.class, id);
        if (r != null) em.remove(r);
    }
}