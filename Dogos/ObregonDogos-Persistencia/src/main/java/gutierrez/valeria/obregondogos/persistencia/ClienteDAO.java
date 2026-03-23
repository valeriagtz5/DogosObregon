/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gutierrez.valeria.obregondogos.persistencia;

import gutierrez.valeria.obregondogos.dominio.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import java.util.List;

/**
 *
 * @author martinbl
 */
public class ClienteDAO implements IClienteDAO {
    @Override
    public void guardar(Cliente cliente, EntityManager em) { // Crear
        em.persist(cliente);
    }

    @Override
    public void actualizar(Cliente cliente, EntityManager em) {
        em.merge(cliente);
    }

    @Override
    public Cliente buscarPorId(Long id, EntityManager em) { // Buscar por ID
        return em.find(Cliente.class, id);
    }

    @Override
    public void eliminar(Long id, EntityManager em) {
        Cliente cliente = em.find(Cliente.class, id);
        if (cliente != null) {
            em.remove(cliente);
        }
    }
    
    // TAREA
    @Override
    public Cliente buscarPorNombre(String nombre, EntityManager em) {
        return em.createQuery("SELECT c FROM Cliente c WHERE c.nombre = :nombre",Cliente.class)
                .setParameter("nombre", nombre)
                .getSingleResult();
    }

    @Override
    public List<Cliente> buscarTodos(EntityManager em) {
        return em.createQuery("SELECT c FROM Cliente c", Cliente.class)
                .setMaxResults(100)
                .getResultList();
    }
    
    @Override
    public boolean existeNombreTelefono(String nombre, String telefono, EntityManager em){
        Long count = em.createQuery("SELECT COUNT(c) FROM Cliente c JOIN c.telefonos t WHERE c.nombre = :nombre AND t = :telefono",Long.class)
                .setParameter("nombre", nombre)
                .setParameter("telefono", telefono)
                .getSingleResult();
        
        return count > 0;
    }

    @Override
    public List<Cliente> clientesMayorGasto(EntityManager em) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);

        Root<Cliente> cliente = cq.from(Cliente.class);
        Join<Object, Object> pedidos = cliente.join("pedidos");

        cq.select(cliente)
          .groupBy(cliente)
          .orderBy(cb.desc(cb.sum(pedidos.get("total"))));

        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Cliente> clientesSinCompras(EntityManager em) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);

        Root<Cliente> cliente = cq.from(Cliente.class);

        cq.select(cliente)
          .where(cb.isEmpty(cliente.get("pedidos")));

        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Cliente> clientesRecomendados(EntityManager em) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);

        Root<Cliente> cliente = cq.from(Cliente.class);

        cq.select(cliente)
          .where(cb.isNotNull(cliente.get("recomendadoPor")));

        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<Object[]> ultimoPedidoPorCliente(EntityManager em) {
        return em.createQuery(
                "SELECT c, MAX(p.fecha) FROM Cliente c JOIN c.pedidos p GROUP BY c", Object[].class)
                .getResultList();
    }
}
