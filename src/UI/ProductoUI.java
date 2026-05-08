package UI;

import java.util.Scanner;

import BLL.ProductoBLL;
import exceptions.ProductoException;
import models.Producto;
import utils.ValidarEntradas;

public class ProductoUI {
    
    private final Scanner sc;
    private final ProductoBLL bll = new ProductoBLL();

    public ProductoUI(Scanner sc) {
        this.sc = sc;
    }

    public void agregarProducto() {
        System.out.println("---     NUEVO PRODUCTO      ---");
        String nombre = ValidarEntradas.leerTexto(sc, "Nombre: ");
        double precio = ValidarEntradas.leerDecimal(sc, "Precio: ");
        int stock = ValidarEntradas.leerEntero(sc, "Inventario: ");

        try {
            bll.agregarProducto(new Producto(nombre, precio, stock));
            System.out.println("... Se ha agregado nuevo producto");
        } catch (ProductoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void eliminarProducto() {
        System.out.println("---     ELIMINAR PRODUCTO   ---");
        int idProducto = ValidarEntradas.leerEntero(sc, "Ingrese id del producto: ");

        try {
            bll.eliminarProducto(idProducto);
            System.out.println("... Se ha eliminado el producto de id "+idProducto);
        } catch (ProductoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void buscarProducto() {
        System.out.println("---     BUSCAR PRODUCTO   ---");
        int idProducto = ValidarEntradas.leerEntero(sc, "Ingrese id del producto: ");

        try {
            Producto p = bll.buscarProducto(idProducto);
            System.out.println(p.toString());
        } catch (ProductoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void actualizarProducto() {
        System.out.println("---     ACTUALIZAR PRODUCTO   ---");
        int idProducto = ValidarEntradas.leerEntero(sc, "Ingrese id del producto: ");
        String nombre = ValidarEntradas.leerTexto(sc, "Nuevo Nombre: ");
        double precio = ValidarEntradas.leerDecimal(sc, "Nuevo Precio: ");
        int stock = ValidarEntradas.leerEntero(sc, "Nuevo Inventario: ");

        try {
            bll.actualizarProducto(idProducto, new Producto(nombre, precio, stock));
            System.out.println("... Se ha actualizado el producto de id "+idProducto);
        } catch (ProductoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void mostrarProductos() {
        try {
            for (Producto p : bll.obtenerTodos()) {
                System.out.println(p);
            }
        } catch (ProductoException e) {
            System.out.println(e.getMessage());
        }
    }
}
