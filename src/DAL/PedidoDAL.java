package DAL;

import java.util.ArrayList;

import models.LineaPedido;
import models.Pedido;
import models.Producto;

public class PedidoDAL {
    private static int idCounter = 1;
    private ArrayList<Pedido> db = new ArrayList<>();
    private ProductoDAL productoDAL = new ProductoDAL();

    public void agregarPedido(Pedido p) {
        actualizarStock(p);
        p.setId(idCounter);
        db.add(p);
        idCounter += 1;
    }

    public ArrayList<Pedido> obtenerTodos() {
        return db;
    }

    private void actualizarStock(Pedido p) {
        for (LineaPedido l : p.getLineas()) {
            Producto producto = l.getProducto();
            producto.setStock(producto.getStock() - l.getCantidad());
            productoDAL.actualizarProducto(producto.getId(), producto);
        }
    }
}
