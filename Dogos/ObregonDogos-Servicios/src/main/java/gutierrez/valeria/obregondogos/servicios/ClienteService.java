package gutierrez.valeria.obregondogos.servicios;

import gutierrez.valeria.obregondogos.dominio.Cliente;
import gutierrez.valeria.obregondogos.persistencia.ClienteDAO;
import gutierrez.valeria.obregondogos.persistencia.IClienteDAO;
import gutierrez.valeria.obregondogos.persistencia.utils.JPAUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class ClienteService implements IClienteService {

    private IClienteDAO clienteDao;

    public ClienteService() {
        this.clienteDao = new ClienteDAO();
    }

    private void validarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }
        if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        
        if (cliente.getApMaterno()== null || cliente.getApMaterno().trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido materno del cliente es obligatorio.");
        }
        
        if(cliente.getTelefonos() == null){
            throw new IllegalArgumentException("El telefono del cliente es obligatorio.");
        }
        
        if (cliente.getFchNac() != null && cliente.getFchNac().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de registro no puede ser posterior a hoy.");
        }
        if (cliente.getClienteRecomienda() == null) {
            // Permitido
        }
    }

    @Override
    public void guardar(Cliente entidad) {
        validarCliente(entidad);
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            for (String tel : entidad.getTelefonos()) {
                if (clienteDao.existeNombreTelefono(entidad.getNombre(), tel, em)) {
                    throw new RuntimeException(
                        "Ya existe un cliente con ese nombre y teléfono: " + tel
                    );
                }
            }
            clienteDao.guardar(entidad, em);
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
    public void actualizar(Cliente entidad) {
        validarCliente(entidad);
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            for (String tel : entidad.getTelefonos()) {
                if (clienteDao.existeNombreTelefono(entidad.getNombre(), tel, em)) {
                    throw new RuntimeException(
                        "Ya existe un cliente con ese nombre y teléfono: " + tel
                    );
                }
            }
            clienteDao.actualizar(entidad, em);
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
    public Cliente buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return clienteDao.buscarPorId(id, em);
        } finally {
            em.close();
        }
    }

    @Override
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            clienteDao.eliminar(id, em);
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
    public List<Cliente> buscarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return clienteDao.buscarTodos(em);
        } finally {
            em.close();
        }
    }

    @Override
    public Cliente buscarPorNombre(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return clienteDao.buscarPorNombre(nombre, em);
        } finally {
            em.close();
        }
    }

    @Override
    public void registrarClienteNuevo(Cliente c) {
        validarCliente(c);
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            for (String tel : c.getTelefonos()) {
                if (clienteDao.existeNombreTelefono(c.getNombre(), tel, em)) {
                    throw new RuntimeException(
                        "Ya existe un cliente con ese nombre y teléfono: " + tel
                    );
                }
            }
            clienteDao.guardar(c, em);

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
    
}
