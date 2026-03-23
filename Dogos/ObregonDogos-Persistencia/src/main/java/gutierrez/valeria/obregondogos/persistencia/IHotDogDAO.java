/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gutierrez.valeria.obregondogos.persistencia;

import gutierrez.valeria.obregondogos.dominio.HotDog;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author martinbl
 */
public interface IHotDogDAO extends IGenericoDAO<HotDog, Long>{
    HotDog buscarPorNombre(String nombre, EntityManager em);
    
    List<Object[]> hotDogsMasVendidos(EntityManager em);
    List<Object[]> hotDogsConIVA(EntityManager em);
    List<HotDog> buscarPorPreferencia(String pref, EntityManager em);
}
