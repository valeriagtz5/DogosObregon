package gutierrez.valeria.obregondogos.servicios;

import gutierrez.valeria.obregondogos.dominio.Cliente;

public interface IClienteService extends IGenericoService<Cliente, Long> {
    Cliente buscarPorNombre(String nombre);
    void registrarClienteNuevo(Cliente c);
}
