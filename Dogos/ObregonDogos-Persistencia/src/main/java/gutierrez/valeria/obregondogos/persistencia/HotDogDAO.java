/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gutierrez.valeria.obregondogos.persistencia;

import gutierrez.valeria.obregondogos.dominio.HotDog;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author martinbl
 */
public class HotDogDAO implements IHotDogDAO {
    @Override
    public void guardar(HotDog hotdog, EntityManager em) {
        em.persist(hotdog);
    }

    @Override
    public void actualizar(HotDog hotdog, EntityManager em) {
        em.merge(hotdog);
    }

    @Override
    public HotDog buscarPorId(Long id, EntityManager em) {
        return em.find(HotDog.class, id);
    }

    @Override
    public void eliminar(Long id, EntityManager em) {
        HotDog hotdog = em.find(HotDog.class, id);
        if (hotdog != null) {
            em.remove(hotdog);
        }
    }
    
    @Override
    public List<HotDog> buscarTodos(EntityManager em) {
        return em.createQuery("SELECT h FROM HotDogs h",HotDog.class)
                .setMaxResults(100)
                .getResultList();
    }
    
    @Override
    public HotDog buscarPorNombre(String nombre, EntityManager em) {
        return em.createQuery(
            "SELECT h FROM HotDog h WHERE h.nombre = :nom", HotDog.class)
            .setParameter("nom", nombre)
            .getSingleResult();
    }

    @Override
    public List<Object[]> hotDogsMasVendidos(EntityManager em) {
        return em.createQuery("SELECT d.hotdog, SUM(d.cantidad) FROM Detalle d GROUP BY d.hotdog ORDER BY SUM(d.cantidad) DESC", Object[].class)
            .setMaxResults(20)
            .getResultList();
    }

    @Override
    public List<Object[]> hotDogsConIVA(EntityManager em) {
        return em.createQuery("SELECT h.nombre, (h.precio * 1.16) FROM HotDog h",Object[].class).getResultList();
    }

    @Override
    public List<HotDog> buscarPorPreferencia(String pref, EntityManager em) {
        return em.createQuery("SELECT h FROM HotDog h WHERE LOWER(h.descripcion) LIKE LOWER(:pref)",HotDog.class)
            .setParameter("pref", "%" + pref + "%")
            .getResultList();
    }
}
