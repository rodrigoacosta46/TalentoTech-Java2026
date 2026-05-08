package UI;

import java.util.ArrayList;
import java.util.Scanner;

import BLL.PedidoBLL;
import BLL.ProductoBLL;
import exceptions.PedidoException;
import exceptions.ProductoException;
import models.LineaPedido;
import models.Pedido;
import models.Producto;
import utils.ValidarEntradas;

public class PedidoUI {
    private final Scanner sc;
    private final PedidoBLL bll = new PedidoBLL();
    private final ProductoBLL productoBLL = new ProductoBLL();

    public PedidoUI(Scanner sc) {
        this.sc = sc;
    }
    
    public void agregarPedido() {
        System.out.println("---     NUEVO PEDIDO    ---");
        String flagSalir = "";
        ArrayList<LineaPedido> lineas = new ArrayList<LineaPedido>();

        try {
            while (!flagSalir.equals("C")) {
                for(Producto p : productoBLL.obtenerTodos()) {
                    System.out.println(p);
                }
                int idProducto = ValidarEntradas.leerEntero(sc, "Ingresar id de producto: ");
                int cantidad = ValidarEntradas.leerEntero(sc, "Ingrese cantidad: ");
                
                lineas.add(new LineaPedido(productoBLL.buscarProducto(idProducto), cantidad));
        
                flagSalir = ValidarEntradas.leerTexto(sc, "Confirmar pedido (C), Continuar (ENTER)").toUpperCase();
            }
            bll.agregarPedido(new Pedido(lineas));
            System.out.println("Se ha registrado el pedido con exito!");
        } catch (PedidoException | ProductoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void mostrarPedidos() {
        System.out.println("---     PEDIDOS     ---");
        try {
            for(Pedido p : bll.obtenerTodos()) {
                System.out.println(p);
            }
        } catch (PedidoException e) {
            System.out.println(e.getMessage());
        }
    }
}
