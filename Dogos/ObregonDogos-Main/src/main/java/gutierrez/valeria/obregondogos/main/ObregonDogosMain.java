/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package gutierrez.valeria.obregondogos.main;

import gutierrez.valeria.obregondogos.dominio.HotDog;
import gutierrez.valeria.obregondogos.dominio.Cliente;
import gutierrez.valeria.obregondogos.dominio.MetodoPago;
import gutierrez.valeria.obregondogos.dominio.Pedido;
import gutierrez.valeria.obregondogos.dominio.PedidoDetalle;
import gutierrez.valeria.obregondogos.servicios.ClienteService;
import gutierrez.valeria.obregondogos.servicios.HotDogService;
import gutierrez.valeria.obregondogos.servicios.IClienteService;
import gutierrez.valeria.obregondogos.servicios.IHotDogService;
import gutierrez.valeria.obregondogos.servicios.IPedidoDetalleService;
import gutierrez.valeria.obregondogos.servicios.IPedidoService;
import gutierrez.valeria.obregondogos.servicios.PedidoDetalleService;
import gutierrez.valeria.obregondogos.servicios.PedidoService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

/**
 *
 * @author valeria
 */
public class ObregonDogosMain {

    public static void main(String[] args) {
        
        IClienteService clienteService = new ClienteService();
        IHotDogService hotDogService = new HotDogService();
        IPedidoService pedidoService = new PedidoService();
        IPedidoDetalleService pedidoDetalleService = new PedidoDetalleService();

        // HotDogs
        HotDog h1 = new HotDog();
        h1.setNombre("Clásico");
        h1.setPrecio(new BigDecimal("50"));
        h1.setIva(new BigDecimal("0.16"));

        HotDog h2 = new HotDog();
        h2.setNombre("Con queso");
        h2.setPrecio(new BigDecimal("60"));
        h2.setIva(new BigDecimal("0.16"));

        HotDog h3 = new HotDog();
        h3.setNombre("Especial");
        h3.setPrecio(new BigDecimal("75"));
        h3.setIva(new BigDecimal("0.16"));

        hotDogService.guardar(h1);
        hotDogService.guardar(h2);
        hotDogService.guardar(h3);

        // Clientes
        Cliente c1 = new Cliente();
        c1.setNombre("Angel");
        c1.setApMaterno("Duarte");
        c1.setApPaterno("Beltran");
        c1.setFchNac(LocalDate.parse("2026-03-23"));
        c1.setTelefonos(Set.of("111"));
        c1.setPreferencias(Set.of("sin cebolla", "extra salsa"));

        Cliente c2 = new Cliente();
        c2.setNombre("Luis");
        c2.setApMaterno("Gutierrez");
        c2.setApPaterno("Lopez");
        c2.setFchNac(LocalDate.parse("2007-03-23"));
        c2.setTelefonos(Set.of("222"));
        c2.setPreferencias(Set.of("con todo", "picante"));

        Cliente c3 = new Cliente();
        c3.setNombre("Maria");
        c3.setApMaterno("Sanchez");
        c3.setApPaterno("Lopez");
        c3.setFchNac(LocalDate.parse("2002-03-23"));
        c3.setTelefonos(Set.of("333"));
        c3.setPreferencias(Set.of("sin mayonesa", "extra queso"));

        Cliente c4 = new Cliente();
        c4.setNombre("Pedro");
        c4.setApMaterno("Martinez");
        c4.setApPaterno("Duarte");
        c4.setFchNac(LocalDate.parse("2002-09-13"));
        c4.setTelefonos(Set.of("444"));
        c4.setPreferencias(Set.of("sin cebolla", "sin picante"));

        Cliente c5 = new Cliente();
        c5.setNombre("Sofia");
        c5.setApMaterno("Sanchez");
        c5.setApPaterno("Lopez");
        c5.setFchNac(LocalDate.parse("2000-10-23"));
        c5.setTelefonos(Set.of("555"));
        c5.setPreferencias(Set.of("extra salsa", "con todo"));

        
        c2.setClienteRecomienda(c1);

        clienteService.registrarClienteNuevo(c1);
        clienteService.registrarClienteNuevo(c2);
        clienteService.registrarClienteNuevo(c3);
        clienteService.registrarClienteNuevo(c4);
        clienteService.registrarClienteNuevo(c5);

        //Pedidos
        for (int i = 0; i < 7; i++) {

            Pedido p = new Pedido();
            p.setCliente(c1);
            p.setFecha(LocalDateTime.now());
            p.setMetodoPago(MetodoPago.EFECTIVO);

            pedidoService.guardar(p);

            PedidoDetalle d1 = new PedidoDetalle();
            d1.setPedido(p);
            d1.setHotdog(h1);
            d1.setCantidad(2);
            d1.setPrecioVenta(h1.getPrecio());
            d1.setSubtotal(h1.getPrecio().multiply(new BigDecimal(2)));

            PedidoDetalle d2 = new PedidoDetalle();
            d2.setPedido(p);
            d2.setHotdog(h2);
            d2.setCantidad(1);
            d2.setPrecioVenta(h2.getPrecio());
            d2.setSubtotal(h2.getPrecio());

            pedidoDetalleService.guardar(d1);
            pedidoDetalleService.guardar(d2);
        }

        /*
        IClienteService clienteService = new ClienteService();
        IHotDogService hotDogService = new HotDogService();
        IPedidoService pedidoService = new PedidoService();
        IPedidoDetalleService pedidoDetalleService = new PedidoDetalleService();

        System.out.println("--- Iniciando Pruebas de Servicios Dogos Obregón ---");

        try {
            // 1. Guardar Cliente
            Cliente cliente = new Cliente();
            cliente.setNombre("Juan");
            cliente.setApPaterno("Pérez");
            cliente.setFchNac(LocalDate.of(1990, 5, 20));
            clienteService.guardar(cliente);
            System.out.println("Cliente guardado exitosamente.");

            // 2. Guardar HotDog
            HotDog hotdog = new HotDog();
            hotdog.setNombre("Dogo Sencillo");
            hotdog.setPrecio(new BigDecimal("35.00"));
            hotdog.setIva(new BigDecimal("0.16"));
            hotDogService.guardar(hotdog);
            System.out.println("HotDog guardado exitosamente.");

            // 3. Crear Pedido
            Pedido pedido = new Pedido();
            pedido.setCliente(cliente);
            pedido.setFecha(LocalDateTime.now());
            pedido.setMetodoPago(MetodoPago.EFECTIVO);
            pedidoService.guardar(pedido);
            System.out.println("Pedido guardado exitosamente.");

            // 4. Crear Detalles de Pedido
            PedidoDetalle detalle = new PedidoDetalle();
            detalle.setPedido(pedido);
            detalle.setHotdog(hotdog);
            detalle.setCantidad(2);
            detalle.setPrecioVenta(hotdog.getPrecio());
            detalle.setSubtotal(hotdog.getPrecio().multiply(new BigDecimal(2)));
            pedidoDetalleService.guardar(detalle);
            System.out.println("Detalle guardado exitosamente.");

            // 5. Prueba de Validaciones (Debe lanzar excepción)
            System.out.println("\nProbando validación de HotDog sin nombre...");
            HotDog hotDogInvalido = new HotDog();
            // Esto lanzará IllegalArgumentException porque el nombre es nulo
            hotDogService.guardar(hotDogInvalido);

        } catch (IllegalArgumentException e) {
            System.out.println("Excepción de validación capturada exitosamente: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Excepción inesperada: " + e.getMessage());
            e.printStackTrace();
        }
    */
        
    }
}
