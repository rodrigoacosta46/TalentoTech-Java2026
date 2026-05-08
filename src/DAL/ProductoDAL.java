package DAL;

import java.util.ArrayList;

import exceptions.ProductoException;
import models.Producto;

public class ProductoDAL {
    private static int idCounter = 1;
    private static ArrayList<Producto> db = new ArrayList<>();
    private static boolean flag = true;

    public ProductoDAL() {
        if (flag) { //genera datos base solo la primera vez
            this.semilla(); 
            flag = false;
        }
    }

    public void agregarProducto(Producto p) {
        p.setId(idCounter);
        db.add(p);
        idCounter += 1;
    }

    public void eliminarProducto(int productoId) {
        db.remove(productoExiste(productoId));
    }

    public Producto buscarProducto(int productoId) {
        return productoExiste(productoId);
    }

    public void actualizarProducto(int productoId, Producto p) {
        Producto producto= productoExiste(productoId);
        producto.setNombre(p.getNombre());
        producto.setPrecio(p.getPrecio());
        producto.setStock(p.getStock());
    }

    public ArrayList<Producto> obtenerTodos() {
        return db;
    }

    private Producto productoExiste(int productoId) {
        for (Producto p : db) {
            if (p.getId() == productoId) {
                return p;
            }
        }
        throw new ProductoException("No se encontró un producto con id " + productoId);
    }

    private void semilla() {
        this.agregarProducto(new Producto("Café molido 500g", 4500, 30));
        this.agregarProducto(new Producto("Yerba mate 1kg", 3200, 50));
        this.agregarProducto(new Producto("Galletitas dulces", 1850, 100));
        this.agregarProducto(new Producto("Aceite de oliva 500ml", 6700, 20));
        this.agregarProducto(new Producto("Chocolate amargo 70%", 2900, 15));
    }
}
