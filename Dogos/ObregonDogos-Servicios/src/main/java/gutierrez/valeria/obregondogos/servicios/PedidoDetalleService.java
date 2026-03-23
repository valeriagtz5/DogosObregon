package gutierrez.valeria.obregondogos.servicios;

import gutierrez.valeria.obregondogos.dominio.PedidoDetalle;
import gutierrez.valeria.obregondogos.persistencia.PedidoDetalleDAO;
import gutierrez.valeria.obregondogos.persistencia.IPedidoDetalleDAO;
import gutierrez.valeria.obregondogos.persistencia.utils.JPAUtil;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;

public class PedidoDetalleService implements IPedidoDetalleService {

    private IPedidoDetalleDAO pedidoDetalleDao;

    public PedidoDetalleService() {
        this.pedidoDetalleDao = new PedidoDetalleDAO();
    }

    private void validarPedidoDetalle(PedidoDetalle detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle del pedido no puede ser nulo.");
        }
        if (detalle.getPedido() == null) {
            throw new IllegalArgumentException("El detalle debe estar asociado a un pedido.");
        }
        if (detalle.getHotdog() == null) {
            throw new IllegalArgumentException("El detalle debe especificar un hotdog.");
        }
        if (detalle.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
    }
    
    private void calcularSubtotal(PedidoDetalle detalle) {
        if (detalle.getHotdog() != null && detalle.getHotdog().getPrecio() != null) {
            BigDecimal precio = detalle.getHotdog().getPrecio();
            BigDecimal cantidad = new BigDecimal(detalle.getCantidad());
            
            // Subtotal = Precio * Cantidad
            BigDecimal subtotal = precio.multiply(cantidad);
            detalle.setSubtotal(subtotal);
        } else {
            throw new IllegalStateException("No se puede calcular el subtotal: HotDog o Precio ausentes.");
        }
    }

    @Override
    public void guardar(PedidoDetalle entidad) {
        validarPedidoDetalle(entidad);
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            pedidoDetalleDao.guardar(entidad, em);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(PedidoDetalle entidad) {
        validarPedidoDetalle(entidad);
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            pedidoDetalleDao.actualizar(entidad, em);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public PedidoDetalle buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return pedidoDetalleDao.buscarPorId(id, em);
        } finally {
            em.close();
        }
    }

    @Override
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            pedidoDetalleDao.eliminar(id, em);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public List<PedidoDetalle> buscarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return pedidoDetalleDao.buscarTodos(em);
        } finally {
            em.close();
        }
    }
}
