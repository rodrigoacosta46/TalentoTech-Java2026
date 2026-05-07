import java.util.Scanner;

import UI.PedidoUI;
import UI.ProductoUI;
import utils.ValidarEntradas;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ProductoUI productoUI = new ProductoUI(sc);
        PedidoUI pedidoUI = new PedidoUI(sc);
        int opcion;

        do {
            System.out.println("---     Menu Principal      ---");

            opcion = ValidarEntradas.leerEntero(sc, "Elija una opcion:\n" +
                                                    "1.Agregar Producto\n" +
                                                    "2.Listar Productos\n" + 
                                                    "3.Buscar Producto\n" + 
                                                    "4.Eliminar Producto\n" + 
                                                    "5.Actualizar Producto\n" +
                                                    "6.Crear Pedido\n" + 
                                                    "7.Listar Pedidos\n" + 
                                                    "8.Salir");
            switch (opcion) {
                case 1 -> productoUI.agregarProducto();
                case 2 -> productoUI.mostrarProductos();
                case 3 -> productoUI.buscarProducto();
                case 4 -> productoUI.eliminarProducto();
                case 5 -> productoUI.actualizarProducto();
                case 6 -> pedidoUI.agregarPedido();
                case 7 -> pedidoUI.mostrarPedidos();
                case 8 -> System.out.println("Gracias por su tiempo");
                default -> System.out.println("Ingrese una opcion valida");
            }
            
        } while (opcion != 8);

        sc.close();
    }
}
