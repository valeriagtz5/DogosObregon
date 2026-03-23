/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gutierrez.valeria.obregondogos.persistencia;
import gutierrez.valeria.obregondogos.dominio.Cliente;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author martinbl
 */
public interface IClienteDAO extends IGenericoDAO<Cliente, Long>{
    Cliente buscarPorNombre(String nombre, EntityManager em);
    boolean existeNombreTelefono(String nombre, String telefono, EntityManager em);
    
    List<Cliente> clientesMayorGasto(EntityManager em);
    List<Cliente> clientesSinCompras(EntityManager em);
    List<Cliente> clientesRecomendados(EntityManager em);
    List<Object[]> ultimoPedidoPorCliente(EntityManager em);
}
