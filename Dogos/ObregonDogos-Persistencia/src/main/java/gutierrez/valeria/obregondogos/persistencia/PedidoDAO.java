/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gutierrez.valeria.obregondogos.persistencia;

import gutierrez.valeria.obregondogos.dominio.Pedido;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author martinbl
 */
public class PedidoDAO implements IPedidoDAO{
    @Override
    public void guardar(Pedido pedido, EntityManager em) {
        em.persist(pedido);
    }

    @Override
    public void actualizar(Pedido pedido, EntityManager em) {
        em.merge(pedido);
    }

    @Override
    public Pedido buscarPorId(Long id, EntityManager em) {
        return em.find(Pedido.class, id);
    }

    @Override
    public void eliminar(Long id, EntityManager em) {
        // Buscamos la instancia manejada antes de eliminar
        Pedido pedido = em.find(Pedido.class, id);
        if (pedido != null) {
            em.remove(pedido);
        }
    }

    @Override
    public List<Pedido> buscarTodos(EntityManager em) {
        return em.createQuery("SELECT p FROM Pedido p",Pedido.class)
                .setMaxResults(100)
                .getResultList();
    }

    @Override
    public Double ticketPromedio(EntityManager em) {
        return em.createQuery("SELECT AVG(p.total) FROM Pedido p", Double.class)
                .getSingleResult();
    }

    @Override
    public List<Object[]> pedidosPorMetodoPago(EntityManager em) {
        return em.createQuery("SELECT p.metodoPago, COUNT(p) FROM Pedido p GROUP BY p.metodoPago", Object[].class)
                .getResultList();
    }

    @Override
    public List<Pedido> pedidosFiltrados(int minArticulos, double totalMin, EntityManager em) {
        return em.createQuery(
        "SELECT p FROM Pedido p JOIN p.detalles d GROUP BY p HAVING COUNT(d) > :minArticulos AND p.total >= :totalMin",Pedido.class)
                .setParameter("minArticulos", (long) minArticulos)
                .setParameter("totalMin", totalMin)
                .getResultList();
    }
}
