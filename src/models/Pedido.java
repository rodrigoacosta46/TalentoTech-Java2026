package models;

import java.util.ArrayList;

public class Pedido {
    private int id;
    private ArrayList<LineaPedido> lineas;
    private double precioTotal;

    public Pedido(ArrayList<LineaPedido> lineas) {
        this.lineas = lineas;
        this.precioTotal = calcularPrecioTotal();
    }

    private double calcularPrecioTotal() {
        double t = 0;
        for (LineaPedido l : lineas) {
            t += l.getProducto().getPrecio() * l.getCantidad();
        }
        return t;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<LineaPedido> getLineas() {
        return this.lineas;
    }

    public double getPrecioTotal() {
        return this.precioTotal;
    }

    public void setPrecioTotal() {
        this.precioTotal = calcularPrecioTotal();
    }

    @Override
    public String toString() {
        String resultado = "Detalle del Pedido de id: " + this.id + "\n";
        for (LineaPedido l : lineas) {
            resultado += l.toString() + "\n";
        }
        resultado += "---   TOTAL A PAGAR: " + this.precioTotal + "     ---";
        return resultado;
    }
}
