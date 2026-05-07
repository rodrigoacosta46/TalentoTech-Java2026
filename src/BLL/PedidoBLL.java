package BLL;

import java.util.ArrayList;

import DAL.PedidoDAL;
import models.LineaPedido;
import models.Pedido;

public class PedidoBLL {
    private final PedidoDAL dal = new PedidoDAL();

    public void agregarPedido(Pedido p) {
        validarPedido(p);
        dal.agregarPedido(p);
    }

    public ArrayList<Pedido> obtenerTodos() {
        ArrayList<Pedido> pedidos = dal.obtenerTodos();
        if (pedidos.isEmpty()) throw new RuntimeException("No hay pedidos que mostrar");
        return pedidos;
    }

    private void validarPedido(Pedido p) {
        if (p.getLineas().isEmpty()) throw new RuntimeException("El pedido debe contener productos");

        int lastId = 0;
        for (LineaPedido l : p.getLineas()) {
            if (l.getProducto().getId() == lastId) throw new RuntimeException("Hay productos repetidos");
            if (l.getCantidad() < 1) throw new RuntimeException("La cantidad debe ser mayor a 1");
            if (l.getProducto().getStock() < l.getCantidad()) throw new RuntimeException("La cantidad de "+ l.getProducto().getNombre() +" supera el abastecimiento actual");
            lastId = l.getProducto().getId();
        }
    }
}