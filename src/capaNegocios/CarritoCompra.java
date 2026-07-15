package capaNegocios;

import java.util.ArrayList;
import java.util.List;
import capaDatos.Productos;

//SOLO se encarga de manejar los productos del carrito y su total.

public class CarritoCompra {

    private List<Productos> productos; //Trae la lista de productos

    public CarritoCompra() {
        productos = new ArrayList<>(); //Crea una nueva lista
    }

    //Agrega un producto al carrito.
    public void agregarProducto(Productos p) {
        if (p != null) {
            productos.add(p);
        }
    }

    //Elimina el producto en la posición indicada (solo si existe)
    public void eliminarProducto(int indice) {
        if (indice >= 0 && indice < productos.size()) {
            productos.remove(indice);
        }
    }

    //Devuelve la lista de productos (para mostrar en la tabla)
    public List<Productos> getProductos() {
        return productos;
    }

    //Calcula el total del carrito usando el precio final de cada producto
    public double calcularTotal() {
        double total = 0;
        for (Productos p : productos) {
            total += p.calcularPrecioFinal();
        }
        return total;
    }
    
    //Si el carrito está vacio
    public boolean estaVacio() {
        return productos.isEmpty();
    }

    //Vacia el carrito
    public void vaciar() {
        productos.clear();
    }
}
