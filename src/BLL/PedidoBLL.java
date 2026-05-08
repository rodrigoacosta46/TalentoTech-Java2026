package BLL;

import java.util.ArrayList;

import DAL.PedidoDAL;
import exceptions.PedidoException;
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
        if (pedidos.isEmpty()) throw new PedidoException("No hay pedidos que mostrar");
        return pedidos;
    }

    private void validarPedido(Pedido p) {
        if (p.getLineas().isEmpty()) throw new PedidoException("El pedido debe contener productos");

        int lastId = 0;
        for (LineaPedido l : p.getLineas()) {
            if (l.getProducto().getId() == lastId) throw new PedidoException("Hay productos repetidos");
            if (l.getCantidad() < 1) throw new PedidoException("La cantidad debe ser mayor a 1");
            if (l.getProducto().getStock() < l.getCantidad()) throw new PedidoException("La cantidad de "+ l.getProducto().getNombre() +" supera el abastecimiento actual");
            lastId = l.getProducto().getId();
        }
    }
}