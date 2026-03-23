/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gutierrez.valeria.obregondogos.persistencia;

import gutierrez.valeria.obregondogos.dominio.Pedido;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author martinbl
 */
public interface IPedidoDAO extends IGenericoDAO<Pedido, Long>{
    Double ticketPromedio(EntityManager em);
    List<Object[]> pedidosPorMetodoPago(EntityManager em);
    List<Pedido> pedidosFiltrados(int minArticulos, double totalMin, EntityManager em);
}
