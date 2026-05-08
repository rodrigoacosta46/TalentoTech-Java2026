package BLL;

import java.util.ArrayList;

import DAL.ProductoDAL;
import exceptions.ProductoException;
import models.Producto;

public class ProductoBLL {
    private final ProductoDAL dal = new ProductoDAL();
    
    public void agregarProducto(Producto p) {
        validarProducto(p);
        dal.agregarProducto(p);
    }
    
    public void eliminarProducto(int productoId) {
        dal.eliminarProducto(productoId);
    }

    public Producto buscarProducto(int productoId) {
        return dal.buscarProducto(productoId);
    }

    public void actualizarProducto(int productoId, Producto p) {
        validarProducto(p);
        dal.actualizarProducto(productoId, p);        
    }

    public ArrayList<Producto> obtenerTodos() {
        ArrayList<Producto> productos = dal.obtenerTodos();
        if (productos.isEmpty()) throw new ProductoException("No hay productos que mostrar");
        return productos;
    }

    public static void validarProducto(Producto p) {
        if (p.getNombre() == null || p.getNombre().trim().isEmpty()) throw new ProductoException("El nombre no puede estar vacío.");
        if (p.getPrecio() < 0) throw new ProductoException("El precio no puede ser negativo.");
        if (p.getStock() < 0) throw new ProductoException("El stock no puede ser negativo.");
    }
}
